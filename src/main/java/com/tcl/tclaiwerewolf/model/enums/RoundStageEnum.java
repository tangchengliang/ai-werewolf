package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum RoundStageEnum {

    NIGHT("黑夜", "0"),
    DAY_SPEECH("白天发言", "1"),
    VOTE_EXILE("投票放逐", "2"),
    EXILE_WILL("放逐遗言", "3");

    private final String text;
    private final String value;

    RoundStageEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    public static RoundStageEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (RoundStageEnum anEnum : RoundStageEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}