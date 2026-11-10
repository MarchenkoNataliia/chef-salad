package ua.knu.chef.chef;

import java.io.IOException;
import ua.knu.chef.io.VegetableSource;
import ua.knu.chef.model.Vegetable;
import ua.knu.chef.salad.Salad;

/**
 * Шеф-кухар, який готує салат з овочів.
 */
public class Chef {

    private final String name;

    public Chef(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ім'я шефа не може бути порожнім");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    /**
     * Готує салат з усіх овочів, які надає джерело.
     */
    public Salad prepareSalad(String saladName, VegetableSource source) throws IOException {
        Salad salad = new Salad(saladName);
        for (Vegetable vegetable : source.loadVegetables()) {
            salad.addIngredient(vegetable);
        }
        return salad;
    }
}