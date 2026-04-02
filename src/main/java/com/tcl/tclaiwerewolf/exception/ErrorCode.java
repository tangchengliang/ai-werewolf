package com.tcl.tclaiwerewolf.exception;


import lombok.Getter;

@Getter
public enum ErrorCode {

    SUCCESS(0, "ok"),
    PARAMS_ERROR(40000, "请求参数错误"),
    NOT_LOGIN_ERROR(40100, "未登录"),
    NO_AUTH_ERROR(40101, "无权限"),
    NOT_FOUND_ERROR(40400, "请求数据不存在"),
    FORBIDDEN_ERROR(40300, "禁止访问"),
    TOO_MANY_REQUEST(42900, "请求过于频繁"),
    SYSTEM_ERROR(50000, "系统内部异常"),
    OPERATION_ERROR(50001, "操作失败"),


    // ===================== 狼人杀游戏专属业务错误（新增） =====================
    GAME_PLAYER_NUM_ERROR(41000, "玩家数量错误，必须配置6名以上玩家"),
    GAME_ROLE_CONFIG_ERROR(41001, "游戏角色配置不合法"),
    GAME_NOT_EXIST_ERROR(41002, "游戏对局不存在"),
    GAME_ALREADY_START_ERROR(41003, "游戏已开始，无法重复操作"),
    GAME_ALREADY_FINISH_ERROR(41004, "游戏已结束，无法操作"),
    GAME_PLAYER_NOT_EXIST(41005, "游戏玩家不存在"),
    GAME_PLAYER_DEAD_ERROR(41006, "玩家已死亡，无法执行操作"),
    GAME_SKILL_USED_ERROR(41007, "技能已使用，无法重复使用"),
    GAME_SKILL_FORBID_ERROR(41008, "当前状态禁止使用该技能"),
    GAME_VOTE_FORMAT_ERROR(41009, "投票详情格式错误"),
    GAME_NIGHT_OPERATE_ERROR(41010, "夜间阶段操作异常"),
    GAME_ROUND_NOT_EXIST(41011, "游戏轮次不存在"),
    GAME_EXILE_NO_PLAYER(41012, "本轮无玩家被放逐");

    /**
     * 状态码
     */
    private final int code;

    /**
     * 信息
     */
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

}
