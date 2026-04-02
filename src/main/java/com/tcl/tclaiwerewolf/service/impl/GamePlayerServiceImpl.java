package com.tcl.tclaiwerewolf.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tcl.tclaiwerewolf.model.entity.GamePlayer;
import com.tcl.tclaiwerewolf.mapper.GamePlayerMapper;
import com.tcl.tclaiwerewolf.service.GamePlayerService;
import org.springframework.stereotype.Service;

/**
 * 对局玩家表 服务层实现。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
@Service
public class GamePlayerServiceImpl extends ServiceImpl<GamePlayerMapper, GamePlayer>  implements GamePlayerService{

}
