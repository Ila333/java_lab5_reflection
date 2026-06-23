package com.Ila333;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование Injector")
class InjectorTest {

    @BeforeEach
    void setUp() {
        // Перезагружаем настройки перед каждым тестом
        Injector.reloadProperties();
    }

    @Test
    @DisplayName("Тест 1: Внедрение зависимостей работает корректно")
    void testInjectDependencies() throws Exception {
        SomeBean bean = new SomeBean();

        assertNull(bean.getField1(), "Поле field1 должно быть null до внедрения");
        assertNull(bean.getField2(), "Поле field2 должно быть null до внедрения");

        Injector.inject(bean);

        assertNotNull(bean.getField1(), "Поле field1 должно быть внедрено");
        assertNotNull(bean.getField2(), "Поле field2 должно быть внедрено");
        assertTrue(bean.getField1() instanceof SomeInterface,
                "field1 должен реализовывать SomeInterface");
        assertTrue(bean.getField2() instanceof SomeOtherInterface,
                "field2 должен реализовывать SomeOtherInterface");
    }

    @Test
    @DisplayName("Тест 2: Проверка правильной реализации для SomeInterface")
    void testCorrectImplementationForSomeInterface() throws Exception {
        SomeBean bean = new SomeBean();
        Injector.inject(bean);

        // Проверяем, что используется SomeImpl (из config.properties)
        assertTrue(bean.getField1() instanceof SomeImpl,
                "field1 должен быть экземпляром SomeImpl");
    }

    @Test
    @DisplayName("Тест 3: Проверка правильной реализации для SomeOtherInterface")
    void testCorrectImplementationForSomeOtherInterface() throws Exception {
        SomeBean bean = new SomeBean();
        Injector.inject(bean);

        // Проверяем, что используется SODoer (из config.properties)
        assertTrue(bean.getField2() instanceof SODoer,
                "field2 должен быть экземпляром SODoer");
    }

    @Test
    @DisplayName("Тест 4: Проверка работы метода foo")
    void testFooMethod() throws Exception {
        SomeBean bean = new SomeBean();
        Injector.inject(bean);

        // Метод не должен выбрасывать исключения
        assertDoesNotThrow(() -> bean.foo(),
                "Метод foo не должен выбрасывать исключения после внедрения");
    }

    @Test
    @DisplayName("Тест 5: Проверка наличия аннотации у полей")
    void testFieldsHaveAnnotation() throws Exception {
        SomeBean bean = new SomeBean();
        Injector.inject(bean);

        // Проверяем через рефлексию, что аннотация есть
        java.lang.reflect.Field field1 = SomeBean.class.getDeclaredField("field1");
        java.lang.reflect.Field field2 = SomeBean.class.getDeclaredField("field2");

        assertTrue(field1.isAnnotationPresent(AutoInjectable.class),
                "Поле field1 должно быть помечено аннотацией @AutoInjectable");
        assertTrue(field2.isAnnotationPresent(AutoInjectable.class),
                "Поле field2 должно быть помечено аннотацией @AutoInjectable");
    }
}