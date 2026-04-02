package com.tcl.tclaiwerewolf.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

import java.io.Serial;

import com.mybatisflex.core.keygen.KeyGenerators;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 狼人杀对局主表 实体类。
 *
 * @author <a href="https://github.com/tangchengliang">程序员 小南瓜</a>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("game_record")
public class GameRecord implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 对局ID
     */
    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
    private Long id;

    /**
     * 对局状态 0-未开始 1-进行中 2-已结束
     */
    @Column("gameStatus")
    private Integer gameStatus;

    /**
     * 对局结果 0-未结束 1-狼人胜利 2-好人胜利
     */
    @Column("gameResult")
    private Integer gameResult;

    /**
     * 游戏人数
     */
    @Column("playerNum")
    private Integer playerNum;

    /**
     * 角色配置
     */
    @Column("roleConfig")
    private String roleConfig;

    /**
     * 人工标星 0-普通 1-精选 2-置顶
     */
    private Integer priority;

    /**
     * 创建用户ID
     */
    @Column("userId")
    private Long userId;

    /**
     * 编辑时间
     */
    @Column("editTime")
    private LocalDateTime editTime;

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
     * 是否删除 0-否 1-是
     */
    @Column(value = "isDelete", isLogicDelete = true)
    private Integer isDelete;

}
