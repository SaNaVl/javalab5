package org.example.injection;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Класс, осуществляющий автоматическое внедрение зависимостей.
 * Находит поля с аннотацией @AutoInjectable и инициализирует их
 * экземплярами классов, указанных в properties-файле.
 */
public class Injector {

    private Properties properties;

    /**
     * Создаёт Injector. Загружает файл свойств с соответствием
     * интерфейс -реализация.
     *
     * @param propertiesPath путь к properties-файлу в resources
     * @throws IOException если файл не найден
     */
    public Injector(String propertiesPath) throws IOException {
        properties = new Properties();
        try (InputStream in = getClass().getClassLoader()
                .getResourceAsStream(propertiesPath)) {
            if (in == null) {
                throw new FileNotFoundException(
                        "Файл свойств не найден: " + propertiesPath);
            }
            properties.load(in);
        }
    }

    /**
     * Внедряет зависимости во все поля объекта,
     * помеченные аннотацией @AutoInjectable.
     * Создаёт экземпляры классов, имена которых
     * указаны в файле свойств.
     *
     * @param object объект, в который нужно внедрить зависимости
     * @return тот же объект с проинициализированными полями
     * @throws RuntimeException если не удалось создать экземпляр
     */
    public <T> T inject(T object) {
        Class<?> clazz = object.getClass();

        // Проходим по всем полям класса
        for (Field field : clazz.getDeclaredFields()) {

            // Проверяем, есть ли аннотация @AutoInjectable
            if (field.isAnnotationPresent(AutoInjectable.class)) {

                // Получаем тип поля (интерфейс)
                Class<?> fieldType = field.getType();
                String interfaceName = fieldType.getName();

                // Ищем реализацию в properties
                String implementationClassName =
                        properties.getProperty(interfaceName);

                if (implementationClassName == null) {
                    throw new RuntimeException(
                            "Не найдена реализация для интерфейса: "
                                    + interfaceName);
                }

                try {
                    // Создаём экземпляр класса-реализации
                    Class<?> implementationClass =
                            Class.forName(implementationClassName);
                    Object implementationInstance =
                            implementationClass.getDeclaredConstructor()
                                    .newInstance();

                    // Делаем поле доступным
                    field.setAccessible(true);

                    // Записываем экземпляр в поле
                    field.set(object, implementationInstance);

                } catch (Exception e) {
                    throw new RuntimeException(
                            "Ошибка внедрения для поля " + field.getName(),
                            e);
                }
            }
        }

        return object;
    }
}