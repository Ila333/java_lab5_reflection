package com.Ila333;

/**
 * Класс, содержащий поля, помеченные аннотацией @AutoInjectable.
 * Инициализация полей происходит через Injector.
 */
public class SomeBean {

    @AutoInjectable
    private SomeInterface field1;

    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Выполняет действия с внедренными зависимостями.
     * Если зависимости не внедрены, вызовет NullPointerException.
     */
    public void foo() {
        field1.doSomething();
        field2.doSomeOther();
    }

    // Геттеры для тестирования
    public SomeInterface getField1() {
        return field1;
    }

    public SomeOtherInterface getField2() {
        return field2;
    }
}