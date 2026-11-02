package ua.knu.chef.factory;

import ua.knu.chef.model.BulbVegetable;
import ua.knu.chef.model.FruitVegetable;
import ua.knu.chef.model.LeafyVegetable;
import ua.knu.chef.model.RootVegetable;
import ua.knu.chef.model.Vegetable;
import ua.knu.chef.model.VegetableType;

/**
 * Фабрика, що створює овочі потрібного типу.
 */
public class VegetableFactory {

    /**
     * Створює овоч заданого типу.
     */
    public Vegetable create(VegetableType type, String name, double weightGrams,
            double caloriesPer100g) {
        return switch (type) {
            case LEAFY -> new LeafyVegetable(name, weightGrams, caloriesPer100g);
            case ROOT -> new RootVegetable(name, weightGrams, caloriesPer100g);
            case FRUIT -> new FruitVegetable(name, weightGrams, caloriesPer100g);
            case BULB -> new BulbVegetable(name, weightGrams, caloriesPer100g);
        };
    }
}