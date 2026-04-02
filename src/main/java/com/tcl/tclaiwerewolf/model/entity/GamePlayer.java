package com.tcl.tclaiwerewolf.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

import java.io.Serial;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 对局玩家表 实体类。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("game_player")
public class GamePlayer implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 玩家ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 对局ID
     */
    @Column("gameId")
    private Long gameId;

    /**
     * 玩家类型 0-AI 1-玩家
     */
    @Column("playerType")
    private Integer playerType;

    /**
     * 座位号
     */
    @Column("seatNum")
    private Integer seatNum;

    /**
     * AI模型名称
     */
    @Column("modelName")
    private String modelName;

    /**
     * AI模型标识
     */
    @Column("modelCode")
    private String modelCode;

    /**
     * 性格标签
     */
    @Column("characterTag")
    private String characterTag;

    /**
     * 角色 0-平民 1-狼人 2-预言家 3-女巫 4-猎人
     */
    @Column("roleType")
    private Integer roleType;

    /**
     * 是否存活 0-死亡 1-存活
     */
    @Column("isAlive")
    private Integer isAlive;

    /**
     * 创建时间
     */
    @Column("createTime")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column("updateTime")
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    @Column(value = "isDelete", isLogicDelete = true)
    private Integer isDelete;

}
