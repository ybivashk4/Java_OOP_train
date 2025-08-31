package org.example.ex01;

public abstract class Animal {
    private final String name;
    private final Integer age;

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public Animal(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

}
