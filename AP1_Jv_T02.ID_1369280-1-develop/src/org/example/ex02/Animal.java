package org.example.ex02;

public abstract class Animal {

    private final String name;
    private final Integer age;
    private final Double weight;

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public Double getWeight() {
        return weight;
    }

    public abstract double getFeedInfoKg();


    public Animal(String name, Integer age, Double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

}
