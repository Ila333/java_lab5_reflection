package com.Ila333;

/**
 * Реализация интерфейса SomeOtherInterface.
 * Выводит "C" при вызове doSomeOther().
 */
public class SODoer implements SomeOtherInterface {
    @Override
    public void doSomeOther() {
        System.out.println("C");
    }
}