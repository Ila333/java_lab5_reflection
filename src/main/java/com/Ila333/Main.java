package com.Ila333;

/**
 * Главный класс для демонстрации работы инжектора зависимостей.
 */
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== ДЕМОНСТРАЦИЯ РАБОТЫ INJECTOR ===\n");

            // Создаем экземпляр SomeBean
            SomeBean bean = new SomeBean();

            System.out.println("1. До внедрения зависимостей:");
            System.out.println("   field1 = " + bean.getField1());
            System.out.println("   field2 = " + bean.getField2());

            // Внедряем зависимости
            System.out.println("\n2. Внедряем зависимости...");
            Injector.inject(bean);

            System.out.println("3. После внедрения:");
            System.out.println("   field1 = " + bean.getField1().getClass().getSimpleName());
            System.out.println("   field2 = " + bean.getField2().getClass().getSimpleName());

            System.out.println("\n4. Вызов bean.foo():");
            bean.foo(); // Должно вывести: A и C

            System.out.println("\n=== ДЕМОНСТРАЦИЯ СМЕНЫ РЕАЛИЗАЦИИ ===");
            System.out.println("Измените config.properties:");
            System.out.println("  com.Ila333.SomeInterface=com.Ila333.OtherImpl");
            System.out.println("Затем перезапустите программу для вывода 'B' вместо 'A'");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}