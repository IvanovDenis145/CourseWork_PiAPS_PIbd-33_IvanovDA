package org.example.Error;

import java.util.UUID;

public class NotFoundException extends RuntimeException {


    public <T> NotFoundException(Class<T> entityClass, Long id) {
        super(String.format("%s с ID %d не найден", getRussianName(entityClass), id));
    }
    public <T> NotFoundException(Class<T> entityClass, String value) {
        super(String.format("%s с ID %d не найден", getRussianName(entityClass), value));
    }

    public <T> NotFoundException(Class<T> entityClass, Long id1, Long id2) {
        super(String.format("%s с ID %d и ID %d не найден", getRussianName(entityClass), id1, id2));
    }

    public NotFoundException(Class<?> entityClass, UUID field) {
        super(String.format("%s с такими данными (поле: %s) не найден",
                getRussianName(entityClass), field));
    }

    private static String getRussianName(Class<?> entityClass) {
        return "Запись";
    }
}
