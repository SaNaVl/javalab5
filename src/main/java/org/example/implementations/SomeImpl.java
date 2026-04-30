package org.example.implementations;

import org.example.interfaces.SomeInterface;

/**
 * Первая реализация SomeInterface — выводит "A".
 */
public class SomeImpl implements SomeInterface {
    @Override
    public void doSomething() {
        System.out.println("A");
    }
}