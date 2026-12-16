package com.chennairide.model;

/** Base class for Rider and Driver (Inheritance). */
public abstract class Person {
    private final String name;
    private final String phone;

    protected Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (" + phone + ")";
    }
}
