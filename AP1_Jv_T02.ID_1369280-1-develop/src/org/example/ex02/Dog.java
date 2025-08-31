package org.example.ex02;

import java.util.Locale;

public class Dog extends Animal {

    public Dog(String name, Integer age, Double weight) {
        super(name, age, weight);
    }

    @Override
    public String toString() {
        return "Dog name = " + getName() + ", age = " + getAge() + ", mass = " + String.format(Locale.ENGLISH, "%.2f", getWeight()) + ", feed = " + String.format(Locale.ENGLISH, "%.2f", getFeedInfoKg());
    }

    @Override
    public double getFeedInfoKg() {
        return getWeight() * 0.3;
    }


}
