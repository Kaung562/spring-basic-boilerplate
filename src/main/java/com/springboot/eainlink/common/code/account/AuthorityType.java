package com.springboot.eainlink.common.code.account;

public enum AuthorityType {

    ADMIN("Admin"),

    USER("User");


    private final String description;

    AuthorityType(String description) {
        this.description = description;
    }
}
