package ua.knu.chef.io;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import ua.knu.chef.salad.SortCriteria;

/**
 * Параметри ініціалізації застосунку з файлу .properties.
 */
public class AppConfig {

    private final Properties properties;

    public AppConfig(Properties properties) {
        this.properties = properties;
    }

    /**
     * Завантажує конфігурацію з файлу в кодуванні UTF-8.
     */
    public static AppConfig load(Path path) throws IOException {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            properties.load(reader);
        }
        return new AppConfig(properties);
    }

    public String getChefName() {
        return require("chef.name");
    }

    public String getSaladName() {
        return require("salad.name");
    }

    public Path getVegetablesFile() {
        return Path.of(require("vegetables.file"));
    }

    public SortCriteria getSortCriteria() {
        return SortCriteria.fromString(require("sort.criteria"));
    }

    public double getMinCalories() {
        return Double.parseDouble(require("calories.min"));
    }

    public double getMaxCalories() {
        return Double.parseDouble(require("calories.max"));
    }

    private String require(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Відсутній параметр: " + key);
        }
        return value.trim();
    }
}