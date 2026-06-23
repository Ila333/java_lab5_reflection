package com.Ila333;

/**
 * Альтернативная реализация интерфейса SomeInterface.
 * Выводит "B" при вызове doSomething().
 */
public class OtherImpl implements SomeInterface {
    @Override
    public void doSomething() {
        System.out.println("B");
    }
}