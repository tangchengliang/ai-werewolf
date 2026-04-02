package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum PlayerAliveEnum {

    ALIVE("存活", 0),
    DIED("死亡", 1);

    private final String text;
    private final Integer code;

    PlayerAliveEnum(String text, Integer code) {
        this.text = text;
        this.code = code;
    }

    public static PlayerAliveEnum getEnumByValue(Integer code) {
        if (ObjUtil.isEmpty(code)) {
            return null;
        }
        for (PlayerAliveEnum anEnum : PlayerAliveEnum.values()) {
            if (anEnum.code.equals(code)) {
                return anEnum;
            }
        }
        return null;
    }
}