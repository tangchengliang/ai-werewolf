package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum PlayerStatusKeyEnum {

    WITCH_HEAL("女巫解药", "witchHeal"),
    WITCH_POISON("女巫毒药", "witchPoison"),
    HUNTER_SHOOT("猎人开枪", "hunterShoot");

    private final String text;
    private final String value;

    PlayerStatusKeyEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    public static PlayerStatusKeyEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (PlayerStatusKeyEnum anEnum : PlayerStatusKeyEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}