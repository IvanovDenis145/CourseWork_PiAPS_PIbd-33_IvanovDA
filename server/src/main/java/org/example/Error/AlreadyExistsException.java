package org.example.Error;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(Class<?> entityClass, String field) {
        super(String.format("%s с такими данными (поле: %s) уже существует",
                getRussianName(entityClass), field));
    }

    public AlreadyExistsException(Class<?> entityClass, Long id1, Long id2) {
        super(String.format("%s с такими данными (поле: %s) и (поле: %s) уже существует",
                getRussianName(entityClass), id1, id2));
    }

    private static String getRussianName(Class<?> entityClass) {
        return "Запись";
    }
}