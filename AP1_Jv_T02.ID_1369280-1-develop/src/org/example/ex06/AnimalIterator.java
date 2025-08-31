package org.example.ex06;

public class AnimalIterator implements BaseIterator<Animal> {
    private final Animal[] animals;
    private int index = 0;

    public AnimalIterator(Animal[] animals) {
        this.animals = animals;
    }

    @Override
    public Animal next() {
        return animals[index++];
    }

    @Override
    public boolean hasNext() {
        return index < animals.length;
    }

    @Override
    public void reset() {
        index = 0;
    }
}
