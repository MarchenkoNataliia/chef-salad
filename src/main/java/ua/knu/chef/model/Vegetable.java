package ua.knu.chef.model;

import java.util.Locale;

/**
 * Базовий абстрактний клас овоча.
 */
public abstract class Vegetable {

    private final String name;
    private final double weightGrams;
    private final double caloriesPer100g;

    /**
     * Створює овоч.
     *
     * @param name            назва овоча
     * @param weightGrams     вага порції, г (більше нуля)
     * @param caloriesPer100g калорійність на 100 г (не менше нуля)
     */
    protected Vegetable(String name, double weightGrams, double caloriesPer100g) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва овоча не може бути порожньою");
        }
        if (weightGrams <= 0) {
            throw new IllegalArgumentException("Вага має бути більшою за нуль");
        }
        if (caloriesPer100g < 0) {
            throw new IllegalArgumentException("Калорійність не може бути від'ємною");
        }
        this.name = name.trim();
        this.weightGrams = weightGrams;
        this.caloriesPer100g = caloriesPer100g;
    }

    public String getName() {
        return name;
    }

    public double getWeightGrams() {
        return weightGrams;
    }

    public double getCaloriesPer100g() {
        return caloriesPer100g;
    }

    /**
     * Повертає калорійність усієї порції овоча.
     */
    public double getTotalCalories() {
        return weightGrams * caloriesPer100g / 100.0;
    }

    /**
     * Повертає назву категорії овоча.
     */
    public abstract String getCategory();

    /**
     * Повертає спосіб підготовки овоча до салату.
     */
    public abstract String getPreparationMethod();

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s [%s]: %.1f г, %.1f ккал/100г, порція %.1f ккал",
                name, getCategory(), weightGrams, caloriesPer100g, getTotalCalories());
    }
}