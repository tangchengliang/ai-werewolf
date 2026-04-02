package com.tcl.tclaiwerewolf.controller;

import cn.hutool.core.util.ObjUtil;
import com.mybatisflex.core.paginate.Page;
import com.tcl.tclaiwerewolf.common.BaseResponse;
import com.tcl.tclaiwerewolf.common.ResultUtils;
import com.tcl.tclaiwerewolf.exception.BusinessException;
import com.tcl.tclaiwerewolf.exception.ErrorCode;
import com.tcl.tclaiwerewolf.model.dto.gamerecord.GameCreateDTO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import com.tcl.tclaiwerewolf.model.entity.GameRecord;
import com.tcl.tclaiwerewolf.service.GameRecordService;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 狼人杀对局主表 控制层。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
@RestController
@RequestMapping("/gameRecord")
public class GameRecordController {

    @Autowired
    private GameRecordService gameRecordService;

    @PostMapping("/create")
    public BaseResponse<Long> createGame(@Validated @RequestBody GameCreateDTO dto) {
        // 校验必须大于6个玩家
        if (ObjUtil.isEmpty(dto.getPlayerList()) || dto.getPlayerList().size() < 6) {
            throw new BusinessException(ErrorCode.GAME_PLAYER_NUM_ERROR);
        }
        // 创建游戏，返回对局ID
        Long gameId = gameRecordService.createGame(dto);
        return ResultUtils.success(gameId);
    }

}
