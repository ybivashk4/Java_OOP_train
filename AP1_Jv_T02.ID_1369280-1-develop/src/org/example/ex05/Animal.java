package org.example.ex05;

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

    public abstract double goToWalk();

    public abstract String toString(long start_time);

}
