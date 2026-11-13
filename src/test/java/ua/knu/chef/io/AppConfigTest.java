package ua.knu.chef.io;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.knu.chef.salad.SortCriteria;

class AppConfigTest {

    @TempDir
    Path tempDir;

    private Properties fullProperties() {
        Properties properties = new Properties();
        properties.setProperty("chef.name", "Шеф Олег");
        properties.setProperty("salad.name", "Вітамінний");
        properties.setProperty("vegetables.file", "data/vegetables.txt");
        properties.setProperty("sort.criteria", "weight");
        properties.setProperty("calories.min", "15");
        properties.setProperty("calories.max", "30.5");
        return properties;
    }

    @Test
    void shouldReadAllParameters() {
        AppConfig config = new AppConfig(fullProperties());
        assertEquals("Шеф Олег", config.getChefName());
        assertEquals("Вітамінний", config.getSaladName());
        assertEquals(Path.of("data/vegetables.txt"), config.getVegetablesFile());
        assertEquals(SortCriteria.WEIGHT, config.getSortCriteria());
        assertEquals(15.0, config.getMinCalories(), 1e-9);
        assertEquals(30.5, config.getMaxCalories(), 1e-9);
    }

    @Test
    void shouldFailOnMissingParameter() {
        Properties properties = fullProperties();
        properties.remove("chef.name");
        AppConfig config = new AppConfig(properties);
        assertThrows(IllegalArgumentException.class, config::getChefName);
    }

    @Test
    void shouldFailOnBlankParameter() {
        Properties properties = fullProperties();
        properties.setProperty("salad.name", "  ");
        AppConfig config = new AppConfig(properties);
        assertThrows(IllegalArgumentException.class, config::getSaladName);
    }

    @Test
    void shouldLoadFromUtf8File() throws IOException {
        Path file = tempDir.resolve("app.properties");
        Files.writeString(file, "chef.name=Шеф Олег\n", StandardCharsets.UTF_8);
        assertEquals("Шеф Олег", AppConfig.load(file).getChefName());
    }

    @Test
    void shouldFailWhenConfigFileIsMissing() {
        Path missing = tempDir.resolve("none.properties");
        assertThrows(IOException.class, () -> AppConfig.load(missing));
    }
}