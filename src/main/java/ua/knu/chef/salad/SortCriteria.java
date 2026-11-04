package ua.knu.chef.salad;

import java.util.Comparator;
import java.util.Locale;
import ua.knu.chef.model.Vegetable;

/**
 * Критерії сортування овочів у салаті.
 */
public enum SortCriteria {
    NAME(Comparator.comparing(Vegetable::getName, String.CASE_INSENSITIVE_ORDER)),
    WEIGHT(Comparator.comparingDouble(Vegetable::getWeightGrams)),
    CALORIES(Comparator.comparingDouble(Vegetable::getTotalCalories)),
    CALORIES_PER_100G(Comparator.comparingDouble(Vegetable::getCaloriesPer100g));

    private final Comparator<Vegetable> comparator;

    SortCriteria(Comparator<Vegetable> comparator) {
        this.comparator = comparator;
    }

    public Comparator<Vegetable> getComparator() {
        return comparator;
    }

    /**
     * Розпізнає критерій за текстом.
     */
    public static SortCriteria fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Критерій сортування не вказано");
        }
        try {
            return valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Невідомий критерій сортування: " + value, e);
        }
    }
}