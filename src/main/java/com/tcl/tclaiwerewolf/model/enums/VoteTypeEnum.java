package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum VoteTypeEnum {

    NORMAL_VOTE("公投", "0"),
    PK_VOTE("PK投票", "1");

    private final String text;
    private final String value;

    VoteTypeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    public static VoteTypeEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (VoteTypeEnum anEnum : VoteTypeEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}