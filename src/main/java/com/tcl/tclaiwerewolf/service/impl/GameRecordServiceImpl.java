package com.tcl.tclaiwerewolf.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tcl.tclaiwerewolf.model.dto.gameplayer.PlayerConfigDTO;
import com.tcl.tclaiwerewolf.model.dto.gamerecord.GameCreateDTO;
import com.tcl.tclaiwerewolf.model.entity.GamePlayer;
import com.tcl.tclaiwerewolf.model.entity.GameRecord;
import com.tcl.tclaiwerewolf.mapper.GameRecordMapper;
import com.tcl.tclaiwerewolf.model.enums.GameResultEnum;
import com.tcl.tclaiwerewolf.model.enums.GameStatusEnum;
import com.tcl.tclaiwerewolf.model.enums.PlayerAliveEnum;
import com.tcl.tclaiwerewolf.model.enums.RoleTypeEnum;
import com.tcl.tclaiwerewolf.service.GamePlayerService;
import com.tcl.tclaiwerewolf.service.GameRecordService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 狼人杀对局主表 服务层实现。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
@Service
public class GameRecordServiceImpl extends ServiceImpl<GameRecordMapper, GameRecord>  implements GameRecordService{

    @Autowired
    private GamePlayerService gamePlayerService;

    /**
     * 事务保证：对局+玩家 要么都成功，要么都失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGame(GameCreateDTO dto) {
        // 1. 构建对局信息
        GameRecord gameRecord = new GameRecord();
        gameRecord.setUserId(dto.getUserId());
        // 默认状态：未开始
        gameRecord.setGameStatus(GameStatusEnum.NOT_START.getCode());
        // 默认结果：未结束
        gameRecord.setGameResult(GameResultEnum.NO_RESULT.getCode());
        // 固定6人
        gameRecord.setPlayerNum(dto.getPlayerCount());
        // 角色配置（自动拼接）
        gameRecord.setRoleConfig(parseRoleConfig(dto.getPlayerList()));

        // 插入对局
        this.save(gameRecord);
        Long gameId = gameRecord.getId();

        // 2. 批量构建玩家
        List<GamePlayer> playerList = buildGamePlayers(dto, gameId);

        // 3. 批量插入玩家
        gamePlayerService.saveBatch(playerList);

        // 返回对局ID
        return gameId;
    }

    @NotNull
    private static List<GamePlayer> buildGamePlayers(GameCreateDTO dto, Long gameId) {
        List<GamePlayer> playerList = new ArrayList<>();
        for (PlayerConfigDTO config : dto.getPlayerList()) {
            GamePlayer player = new GamePlayer();
            player.setGameId(gameId);
            player.setSeatNum(config.getSeatNum());
            player.setModelName(config.getModelName());
            player.setModelCode(config.getModelCode());
            player.setCharacterTag(config.getCharacterTag());
            player.setRoleType(config.getRoleType());
            player.setIsAlive(PlayerAliveEnum.ALIVE.getCode());
            playerList.add(player);
        }
        return playerList;
    }

    /**
     * 从玩家配置中解析角色数量，返回格式：2平民2狼人1预言家1女巫
     */
    private String parseRoleConfig(List<PlayerConfigDTO> playerList) {
        // 统计角色数量
        Map<Integer, Integer> roleCountMap = new HashMap<>();

        for (PlayerConfigDTO player : playerList) {
            Integer roleType = player.getRoleType();
            if (ObjUtil.isEmpty(roleType)) {
                continue;
            }
            roleCountMap.put(roleType, roleCountMap.getOrDefault(roleType, 0) + 1);
        }

        // 按固定顺序拼接
        StringBuilder sb = new StringBuilder();

        // 平民
        Integer villagerCount = roleCountMap.getOrDefault(RoleTypeEnum.VILLAGER.getCode(), 0);
        if (villagerCount > 0) {
            sb.append(villagerCount).append(RoleTypeEnum.VILLAGER.getText());
        }

        // 狼人
        Integer wolfCount = roleCountMap.getOrDefault(RoleTypeEnum.WOLF.getCode(), 0);
        if (wolfCount > 0) {
            sb.append(wolfCount).append(RoleTypeEnum.WOLF.getText());
        }

        // 预言家
        Integer seerCount = roleCountMap.getOrDefault(RoleTypeEnum.SEER.getCode(), 0);
        if (seerCount > 0) {
            sb.append(seerCount).append(RoleTypeEnum.SEER.getText());
        }

        // 女巫
        Integer witchCount = roleCountMap.getOrDefault(RoleTypeEnum.WITCH.getCode(), 0);
        if (witchCount > 0) {
            sb.append(witchCount).append(RoleTypeEnum.WITCH.getText());
        }

        // 猎人
        Integer hunterCount = roleCountMap.getOrDefault(RoleTypeEnum.HUNTER.getCode(), 0);
        if (hunterCount > 0) {
            sb.append(hunterCount).append(RoleTypeEnum.HUNTER.getText());
        }

        return sb.toString();
    }
}
