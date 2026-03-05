package com.people.management.dto;

public interface IPersonInfo {
    Long getId();
    String getName();
    String getEmail();

    default String toDisplay() {
        return String.format("Person[id=%s, name=%s, email=%s]", getId(), getName(), getEmail());
    }
}
