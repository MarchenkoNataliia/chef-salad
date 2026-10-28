package ua.knu.chef.model;

import java.util.Locale;

/**
 * Тип овоча, що використовується у файлі даних.
 */
public enum VegetableType {
    LEAFY, ROOT, FRUIT, BULB;

    /**
     * Розпізнає тип за текстом (регістр і пробіли не мають значення).
     */
    public static VegetableType fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Тип овоча не вказано");
        }
        try {
            return valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Невідомий тип овоча: " + value, e);
        }
    }
}