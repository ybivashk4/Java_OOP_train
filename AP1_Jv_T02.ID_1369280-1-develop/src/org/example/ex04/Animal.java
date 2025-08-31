package org.example.ex04;

public abstract class Animal {
    private final String name;
    private Integer age;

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

    public Animal Grow() {
        age++;
        return this;
    }

    
}
