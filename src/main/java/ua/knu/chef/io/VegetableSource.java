package ua.knu.chef.io;

import java.io.IOException;
import java.util.List;
import ua.knu.chef.model.Vegetable;

/**
 * Джерело овочів, з якого шеф-кухар бере продукти.
 */
public interface VegetableSource {

    List<Vegetable> loadVegetables() throws IOException;
}