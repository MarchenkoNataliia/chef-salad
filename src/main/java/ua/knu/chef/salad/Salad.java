package ua.knu.chef.salad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import ua.knu.chef.model.Vegetable;

/**
 * Салат — набір овочів з підрахунком калорійності, сортуванням і пошуком.
 */
public class Salad {

    private final String name;
    private final List<Vegetable> ingredients = new ArrayList<>();

    public Salad(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва салату не може бути порожньою");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    /**
     * Додає овоч до салату.
     */
    public void addIngredient(Vegetable vegetable) {
        ingredients.add(Objects.requireNonNull(vegetable, "Овоч не може бути null"));
    }

    /**
     * Повертає незмінний список овочів.
     */
    public List<Vegetable> getIngredients() {
        return Collections.unmodifiableList(ingredients);
    }

    public double getTotalCalories() {
        return ingredients.stream().mapToDouble(Vegetable::getTotalCalories).sum();
    }

    public double getTotalWeight() {
        return ingredients.stream().mapToDouble(Vegetable::getWeightGrams).sum();
    }

    /**
     * Повертає новий список овочів, відсортований за критерієм (склад салату не змінюється).
     */
    public List<Vegetable> sortedBy(SortCriteria criteria) {
        List<Vegetable> result = new ArrayList<>(ingredients);
        result.sort(criteria.getComparator());
        return result;
    }

    /**
     * Знаходить овочі, калорійність порції яких лежить у діапазоні [min; max].
     */
    public List<Vegetable> findByCaloriesRange(double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("Мінімум не може бути більшим за максимум");
        }
        List<Vegetable> result = new ArrayList<>();
        for (Vegetable vegetable : ingredients) {
            double calories = vegetable.getTotalCalories();
            if (calories >= min && calories <= max) {
                result.add(vegetable);
            }
        }
        return result;
    }
}