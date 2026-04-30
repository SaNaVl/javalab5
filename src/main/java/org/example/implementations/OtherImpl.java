package org.example.implementations;

import org.example.interfaces.SomeInterface;

/**
 * Вторая реализация SomeInterface — выводит "B".
 */
public class OtherImpl implements SomeInterface {
    @Override
    public void doSomething() {
        System.out.println("B");
    }
}