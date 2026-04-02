package com.tcl.tclaiwerewolf.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum GameStatusEnum {

    NOT_START("未开始", 0),
    IN_PROGRESS("进行中", 1),
    FINISHED("已结束", 2);

    private final String text;
    private final Integer code;

    GameStatusEnum(String text, Integer code) {
        this.text = text;
        this.code = code;
    }

    public static GameStatusEnum getEnumByValue(Integer code) {
        if (ObjUtil.isEmpty(code)) {
            return null;
        }
        for (GameStatusEnum anEnum : GameStatusEnum.values()) {
            if (anEnum.code.equals(code)) {
                return anEnum;
            }
        }
        return null;
    }
}