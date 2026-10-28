package ua.knu.chef.model;

/**
 * Плодовий овоч (помідор, огірок).
 */
public class FruitVegetable extends Vegetable {

    public FruitVegetable(String name, double weightGrams, double caloriesPer100g) {
        super(name, weightGrams, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Плодовий";
    }

    @Override
    public String getPreparationMethod() {
        return "Помити та нарізати часточками";
    }
}