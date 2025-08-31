package org.example.ex05;

import java.util.concurrent.TimeUnit;

public class Cat extends Animal {
    public Cat(String name, Integer age) {
        super(name, age);
    }

    @Override
    public String toString() {
        return "Cat name = " + getName() + ", age = " + getAge();
    }

    @Override
    public double goToWalk() {
        try {
            TimeUnit.SECONDS.sleep((long) ((double) getAge() * 0.25));

        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        return ((double) getAge() * 0.25);
    }

    public String toString(long start_time) {
        return "Cat name = " + getName() + ", age = " + getAge() + ", start time = " + start_time + ", end time = " + goToWalk() + start_time;
    }
}
