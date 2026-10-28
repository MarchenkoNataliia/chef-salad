package ua.knu.chef.model;

/**
 * Коренеплід (морква, буряк).
 */
public class RootVegetable extends Vegetable {

    public RootVegetable(String name, double weightGrams, double caloriesPer100g) {
        super(name, weightGrams, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Коренеплід";
    }

    @Override
    public String getPreparationMethod() {
        return "Очистити та нарізати соломкою";
    }
}