package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum RoleTypeEnum {

    VILLAGER("平民", 0),
    WOLF("狼人", 1),
    SEER("预言家", 2),
    WITCH("女巫", 3),
    HUNTER("猎人", 4);

    private final String text;
    private final Integer code;

    RoleTypeEnum(String text, Integer code) {
        this.text = text;
        this.code = code;
    }

    public static RoleTypeEnum getEnumByValue(Integer value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (RoleTypeEnum anEnum : RoleTypeEnum.values()) {
            if (anEnum.code.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}