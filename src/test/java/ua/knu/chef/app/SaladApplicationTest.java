package ua.knu.chef.app;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.knu.chef.io.AppConfig;

class SaladApplicationTest {

    @TempDir
    Path tempDir;

    private String run(double min, double max) throws IOException {
        Path data = Files.writeString(tempDir.resolve("v.txt"),
                "ROOT;Морква;100;41\nFRUIT;Огірок;100;15\n");
        Properties properties = new Properties();
        properties.setProperty("chef.name", "Олег");
        properties.setProperty("salad.name", "Тестовий");
        properties.setProperty("vegetables.file", data.toString());
        properties.setProperty("sort.criteria", "CALORIES");
        properties.setProperty("calories.min", String.valueOf(min));
        properties.setProperty("calories.max", String.valueOf(max));

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        new SaladApplication(out).run(new AppConfig(properties));
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void shouldPrintSaladInformation() throws IOException {
        String output = run(10, 20);
        assertTrue(output.contains("Шеф-кухар: Олег"));
        assertTrue(output.contains("Салат: Тестовий"));
        assertTrue(output.contains("Загальна калорійність: 56.0 ккал"));
        assertTrue(output.contains("відсортовані за критерієм CALORIES"));
    }

    @Test
    void shouldPrintVegetablesFoundInRange() throws IOException {
        String output = run(10, 20);
        String afterRange = output.substring(output.indexOf("від 10.0 до 20.0"));
        assertTrue(afterRange.contains("Огірок"));
        assertTrue(!afterRange.contains("Морква"));
    }

    @Test
    void shouldReportWhenNothingFound() throws IOException {
        assertTrue(run(1000, 2000).contains("(не знайдено)"));
    }
}