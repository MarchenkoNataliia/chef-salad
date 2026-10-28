package ua.knu.chef.model;

/**
 * Листовий овоч (салат, шпинат).
 */
public class LeafyVegetable extends Vegetable {

    public LeafyVegetable(String name, double weightGrams, double caloriesPer100g) {
        super(name, weightGrams, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Листовий";
    }

    @Override
    public String getPreparationMethod() {
        return "Помити та порвати руками";
    }
}