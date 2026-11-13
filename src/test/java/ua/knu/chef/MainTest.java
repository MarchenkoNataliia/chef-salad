package ua.knu.chef;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class MainTest {

    @TempDir
    Path tempDir;

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream buffer;

    @BeforeEach
    void redirectOutput() {
        buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void shouldRunWithGivenConfig() throws IOException {
        Path data = Files.writeString(tempDir.resolve("v.txt"), "ROOT;Морква;100;41\n");
        Path config = Files.writeString(tempDir.resolve("app.properties"),
                "chef.name=Олег\nsalad.name=Тест\nvegetables.file="
                        + data.toString().replace("\\", "/")
                        + "\nsort.criteria=NAME\ncalories.min=0\ncalories.max=100\n");

        Main.main(new String[] {config.toString()});

        assertTrue(buffer.toString(StandardCharsets.UTF_8).contains("Салат: Тест"));
    }

    @Test
    void shouldPrintErrorWhenConfigIsMissing() {
        Main.main(new String[] {tempDir.resolve("nope.properties").toString()});
        assertTrue(buffer.toString(StandardCharsets.UTF_8).contains("Помилка"));
    }

    @Test
    void shouldPrintErrorWhenConfigIsInvalid() throws IOException {
        Path config = Files.writeString(tempDir.resolve("bad.properties"), "chef.name=Олег\n");
        Main.main(new String[] {config.toString()});
        assertTrue(buffer.toString(StandardCharsets.UTF_8).contains("Помилка"));
    }

    @Test
    void shouldUseDefaultConfigPathWithoutArguments() {
        Main.main(new String[0]);
        assertTrue(!buffer.toString(StandardCharsets.UTF_8).isEmpty());
    }
}