package com.tcl.tclaiwerewolf.model.dto.gamerecord;

import com.tcl.tclaiwerewolf.model.dto.gameplayer.PlayerConfigDTO;
import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Data
public class GameCreateDTO {

    /**
     * 创建用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /**
     * 玩家配置
     */
    @NotEmpty(message = "玩家配置不能为空")
    @Valid
    private List<PlayerConfigDTO> playerList;

    /**
     * 玩家数量
     */
    private Integer playerCount;
}