package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum GameResultEnum {

    NO_RESULT("未结束", 0),
    WOLF_WIN("狼人胜利", 1),
    GOOD_WIN("好人胜利", 2);

    private final String text;
    private final Integer code;

    GameResultEnum(String text, Integer code) {
        this.text = text;
        this.code = code;
    }

    public static GameResultEnum getEnumByValue(Integer value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (GameResultEnum anEnum : GameResultEnum.values()) {
            if (anEnum.code.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}