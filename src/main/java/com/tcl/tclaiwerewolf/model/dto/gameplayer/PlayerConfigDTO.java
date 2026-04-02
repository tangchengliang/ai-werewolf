package com.tcl.tclaiwerewolf.model.dto.gameplayer;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 玩家配置参数（前端传递：每个玩家的模型、角色、标签）
 */
@Data
public class PlayerConfigDTO {

    /**
     * 座位号 1-6
     */
    @NotNull(message = "座位号不能为空")
    private Integer seatNum;

    /**
     * AI模型名称
     */
    @NotBlank(message = "模型名称不能为空")
    private String modelName;

    /**
     * AI模型编码
     */
    @NotBlank(message = "模型标识不能为空")
    private String modelCode;

    /**
     * 性格标签
     */
    @NotBlank(message = "性格标签不能为空")
    private String characterTag;

    /**
     * 角色类型 0-平民 1-狼人 2-预言家 3-女巫 4-猎人
     */
    @NotNull(message = "角色类型不能为空")
    private Integer roleType;
}