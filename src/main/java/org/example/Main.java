package org.example;

import org.example.injection.Injector;

/**
 * Точка входа. Демонстрирует работу Injector.
 */
public class Main {
    public static void main(String[] args) {
        try {
            Injector injector = new Injector("properties.properties");

            System.out.println("Тест AutoInjectable");

            SomeBean sb = injector.inject(new SomeBean());
            System.out.print("Результат foo(): ");
            sb.foo();  // A и C


        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}