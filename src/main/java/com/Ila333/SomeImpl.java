package com.Ila333;

/**
 * Реализация интерфейса SomeInterface.
 * Выводит "A" при вызове doSomething().
 */
public class SomeImpl implements SomeInterface {
    @Override
    public void doSomething() {
        System.out.println("A");
    }
}