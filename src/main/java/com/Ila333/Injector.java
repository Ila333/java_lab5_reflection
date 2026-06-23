package com.Ila333;

import java.io.InputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Класс для внедрения зависимостей через рефлексию.
 * Использует файл настроек config.properties для определения,
 * какой класс использовать в качестве реализации интерфейса.
 */
public class Injector {

    private static final String CONFIG_FILE = "config.properties";
    private static Properties properties;

    static {
        loadProperties();
    }

    /**
     * Загружает файл настроек config.properties.
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = Injector.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (input == null) {
                throw new RuntimeException("Файл конфигурации не найден: " + CONFIG_FILE);
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Ошибка загрузки файла конфигурации: " + CONFIG_FILE, e);
        }
    }

    /**
     * Внедряет зависимости в переданный объект.
     * Ищет поля, помеченные аннотацией @AutoInjectable,
     * и инициализирует их экземплярами классов из файла настроек.
     *
     * @param object объект, в который нужно внедрить зависимости
     * @return тот же объект с внедренными зависимостями
     * @throws Exception если не удалось создать экземпляр класса
     */
    public static Object inject(Object object) throws Exception {
        // Получаем все поля класса (включая приватные)
        Field[] fields = object.getClass().getDeclaredFields();

        for (Field field : fields) {
            // Проверяем, есть ли аннотация @AutoInjectable
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                // Получаем тип поля (интерфейс)
                Class<?> fieldType = field.getType();

                // Получаем имя класса-реализации из файла настроек
                String implementationClassName = properties.getProperty(fieldType.getName());

                if (implementationClassName == null) {
                    throw new RuntimeException(
                            "Не найдена реализация для интерфейса: " + fieldType.getName()
                    );
                }

                // Создаем экземпляр класса-реализации
                Class<?> implementationClass = Class.forName(implementationClassName);
                Object implementation = implementationClass.getDeclaredConstructor().newInstance();

                // Делаем поле доступным для записи
                field.setAccessible(true);

                // Устанавливаем значение поля
                field.set(object, implementation);
            }
        }

        return object;
    }

    /**
     * Перезагружает файл настроек (полезно для тестирования).
     */
    public static void reloadProperties() {
        properties.clear();
        loadProperties();
    }
}