package org.example.implementations;

import org.example.interfaces.SomeOtherInterface;

/**
 * Реализация SomeOtherInterface — выводит "C".
 */
public class SODOer implements SomeOtherInterface {
    @Override
    public void doSomeOther() {
        System.out.println("C");
    }
}