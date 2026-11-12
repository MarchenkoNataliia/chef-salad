package ua.knu.chef.app;

import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import java.util.Locale;
import ua.knu.chef.chef.Chef;
import ua.knu.chef.io.AppConfig;
import ua.knu.chef.io.FileVegetableSource;
import ua.knu.chef.model.Vegetable;
import ua.knu.chef.salad.Salad;
import ua.knu.chef.salad.SortCriteria;

/**
 * Сценарій роботи застосунку: приготувати салат, порахувати калорії,
 * відсортувати овочі та знайти овочі за діапазоном калорійності.
 */
public class SaladApplication {

    private final PrintStream out;

    public SaladApplication(PrintStream out) {
        this.out = out;
    }

    /**
     * Виконує сценарій за параметрами конфігурації.
     */
    public void run(AppConfig config) throws IOException {
        Chef chef = new Chef(config.getChefName());
        Salad salad = chef.prepareSalad(config.getSaladName(),
                new FileVegetableSource(config.getVegetablesFile()));

        out.println("Шеф-кухар: " + chef.getName());
        out.println("Салат: " + salad.getName());
        out.println("Склад салату:");
        printList(salad.getIngredients());
        out.printf(Locale.ROOT, "Загальна вага: %.1f г%n", salad.getTotalWeight());
        out.printf(Locale.ROOT, "Загальна калорійність: %.1f ккал%n", salad.getTotalCalories());

        SortCriteria criteria = config.getSortCriteria();
        out.println("Овочі, відсортовані за критерієм " + criteria + ":");
        printList(salad.sortedBy(criteria));

        double min = config.getMinCalories();
        double max = config.getMaxCalories();
        out.printf(Locale.ROOT, "Овочі з калорійністю порції від %.1f до %.1f ккал:%n", min, max);
        List<Vegetable> found = salad.findByCaloriesRange(min, max);
        if (found.isEmpty()) {
            out.println("  (не знайдено)");
        } else {
            printList(found);
        }
    }

    private void printList(List<Vegetable> vegetables) {
        for (Vegetable vegetable : vegetables) {
            out.println("  - " + vegetable);
        }
    }
}