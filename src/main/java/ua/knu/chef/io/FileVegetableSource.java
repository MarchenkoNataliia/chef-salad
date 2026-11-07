package ua.knu.chef.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import ua.knu.chef.factory.VegetableFactory;
import ua.knu.chef.model.Vegetable;
import ua.knu.chef.model.VegetableType;

/**
 * Читає овочі з текстового файлу формату {@code тип;назва;вага;калорійність}.
 */
public class FileVegetableSource implements VegetableSource {

    private static final String SEPARATOR = ";";
    private static final String COMMENT_PREFIX = "#";
    private static final int FIELDS_COUNT = 4;

    private final Path file;
    private final VegetableFactory factory = new VegetableFactory();

    public FileVegetableSource(Path file) {
        this.file = file;
    }

    @Override
    public List<Vegetable> loadVegetables() throws IOException {
        List<String> lines = Files.readAllLines(file);
        List<Vegetable> vegetables = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty() || line.startsWith(COMMENT_PREFIX)) {
                continue;
            }
            vegetables.add(parseLine(line, i + 1));
        }
        return vegetables;
    }

    private Vegetable parseLine(String line, int lineNumber) {
        String[] parts = line.split(SEPARATOR);
        if (parts.length != FIELDS_COUNT) {
            throw new IllegalArgumentException("Рядок " + lineNumber + ": очікується "
                    + FIELDS_COUNT + " поля через ';'");
        }
        try {
            return factory.create(VegetableType.fromString(parts[0]), parts[1],
                    Double.parseDouble(parts[2].trim()), Double.parseDouble(parts[3].trim()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Рядок " + lineNumber + ": " + e.getMessage(), e);
        }
    }
}