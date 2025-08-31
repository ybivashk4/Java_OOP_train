package org.example.ex05;

import java.util.concurrent.TimeUnit;

public class Dog extends Animal {
    public Dog(String name, Integer age) {
        super(name, age);
    }

    @Override
    public String toString() {
        return "Dog name = " + getName() + ", age = " + getAge();
    }

    @Override
    public double goToWalk() {
        try {
            TimeUnit.SECONDS.sleep((long) ((double) getAge() * 0.5));

        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        return ((double) getAge() * 0.5);
    }

    public String toString(long start_time) {
        return "Dog name = " + getName() + ", age = " + getAge() + ", start time = " + start_time + ", end time = " + goToWalk() + start_time;
    }
}
