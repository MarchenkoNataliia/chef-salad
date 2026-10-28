package ua.knu.chef.model;

/**
 * Цибулинний овоч (цибуля).
 */
public class BulbVegetable extends Vegetable {

    public BulbVegetable(String name, double weightGrams, double caloriesPer100g) {
        super(name, weightGrams, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Цибулинний";
    }

    @Override
    public String getPreparationMethod() {
        return "Очистити та нарізати кільцями";
    }
}