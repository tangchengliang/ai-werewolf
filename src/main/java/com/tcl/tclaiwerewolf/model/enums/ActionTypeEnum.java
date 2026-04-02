package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum ActionTypeEnum {

    WOLF_KILL("狼人刀人", "1"),
    SEER_CHECK("预言家验人", "2"),
    WITCH_HEAL("女巫解药", "3"),
    WITCH_POISON("女巫毒药", "4"),
    HUNTER_SHOOT("猎人开枪", "5");

    private final String text;
    private final String value;

    ActionTypeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    public static ActionTypeEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (ActionTypeEnum anEnum : ActionTypeEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}