package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum SpeechTypeEnum {

    PUBLIC_SPEECH("公开发言", "1"),
    EXILE_WILL("放逐遗言", "2"),
    GOD_ANNOUNCE("上帝公告", "3");

    private final String text;
    private final String value;

    SpeechTypeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    public static SpeechTypeEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (SpeechTypeEnum anEnum : SpeechTypeEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}