package com.springboot.eainlink.common.code.account;

import com.springboot.eainlink.common.code.CommonStateNotFoundException;
import lombok.Getter;

@Getter
public enum UserAccountRole {

    Customer(1),

    Agent(2),

    Owner(3);

    private final int value;

    UserAccountRole(int value) {
        this.value = value;
    }

    public static UserAccountRole parse(int value) {
        for (UserAccountRole state : UserAccountRole.values()) {
            if (state.value == value) {
                return state;
            }
        }
        throw new CommonStateNotFoundException(String.valueOf(value));
    }

    public static UserAccountRole parseName(String name) {
        for (UserAccountRole state: UserAccountRole.values()) {
            if (state.name().equalsIgnoreCase(name)) {
                return state;
            }
        }
        throw new CommonStateNotFoundException(name);
    }
}
