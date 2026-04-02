package com.tcl.tclaiwerewolf.controller;

import com.mybatisflex.core.paginate.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import com.tcl.tclaiwerewolf.model.entity.GamePlayer;
import com.tcl.tclaiwerewolf.service.GamePlayerService;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 对局玩家表 控制层。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
@RestController
@RequestMapping("/gamePlayer")
public class GamePlayerController {

    @Autowired
    private GamePlayerService gamePlayerService;


}
