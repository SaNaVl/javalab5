package org.example;

import org.example.injection.AutoInjectable;
import org.example.interfaces.SomeInterface;
import org.example.interfaces.SomeOtherInterface;

/**
 * Тестовый класс с полями, которые будут заполнены Injector-ом.
 */
public class SomeBean {

    @AutoInjectable
    private SomeInterface field1;

    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Вызывает методы у внедрённых зависимостей.
     * Если поля не инициализированы - будет NullPointerException.
     */
    public void foo() {
        field1.doSomething();
        field2.doSomeOther();
    }
}