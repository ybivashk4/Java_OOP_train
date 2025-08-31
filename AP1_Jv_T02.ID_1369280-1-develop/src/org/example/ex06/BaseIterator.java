package org.example.ex06;

public interface BaseIterator<T> {
    boolean hasNext();

    T next();

    void reset();
}
