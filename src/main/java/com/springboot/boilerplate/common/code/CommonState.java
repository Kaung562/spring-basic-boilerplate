package com.springboot.boilerplate.common.code;

import lombok.Getter;

@Getter
public enum CommonState {

    DELETED(0),

    ACTIVE(1),

    INACTIVE(9);

    private final int value;

    CommonState(int value) {
        this.value = value;
    }

    public static CommonState parse(int value) {
        for (CommonState state : CommonState.values()) {
            if (state.value == value) {
                return state;
            }
        }
        throw new CommonStateNotFoundException(String.valueOf(value));
    }

    public static CommonState parseName(String name) {
        for (CommonState state : CommonState.values()) {
            if (state.name().equalsIgnoreCase(name)) {
                return state;
            }
        }
        throw new CommonStateNotFoundException(name);
    }
}
