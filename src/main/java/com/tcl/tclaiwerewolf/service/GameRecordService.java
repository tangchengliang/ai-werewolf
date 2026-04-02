package com.tcl.tclaiwerewolf.service;

import com.mybatisflex.core.service.IService;
import com.tcl.tclaiwerewolf.model.dto.gamerecord.GameCreateDTO;
import com.tcl.tclaiwerewolf.model.entity.GameRecord;

/**
 * 狼人杀对局主表 服务层。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
public interface GameRecordService extends IService<GameRecord> {

    /**
     * 创建对局 + 批量创建玩家
     */
    Long createGame(GameCreateDTO dto);
}
