package org.example.ex05;

import java.util.Locale;

public class Walker extends Thread {
    private final Animal pet;
    private final long startTime;

    public Walker(Animal pet, long startTime) {
        this.pet = pet;
        this.startTime = startTime;
    }

    @Override
    public void run() {
        System.out.println(pet + ", start time: " + String.format(Locale.ENGLISH, "%.2f", (double) startTime / 100) + ", end time = " + String.format(Locale.ENGLISH, "%.2f", (double) startTime / 100 + pet.goToWalk()));
    }
}
