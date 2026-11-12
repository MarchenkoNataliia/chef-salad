package ua.knu.chef;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import ua.knu.chef.app.SaladApplication;
import ua.knu.chef.io.AppConfig;

/**
 * Точка входу. Необов'язковий аргумент — шлях до файлу конфігурації.
 */
public final class Main {

    private static final String DEFAULT_CONFIG = "config/app.properties";

    private Main() {
    }

    public static void main(String[] args) {
        Path configPath = Path.of(args.length > 0 ? args[0] : DEFAULT_CONFIG);
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        try {
            AppConfig config = AppConfig.load(configPath);
            new SaladApplication(out).run(config);
        } catch (IOException | IllegalArgumentException e) {
            out.println("Помилка: " + e.getMessage());
        }
    }
}