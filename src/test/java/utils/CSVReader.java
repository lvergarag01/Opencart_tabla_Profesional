package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class CSVReader {

    private CSVReader() {
    }

    public static List<String[]> getDataFromResources(String resourcePath) {
        List<String[]> data = new ArrayList<>();

        try (InputStream inputStream = CSVReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("No se encontró el recurso: " + resourcePath);
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                reader.lines()
                        .skip(1)
                        .map(String::trim)
                        .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                        .map(line -> line.split(",", 2))
                        .filter(values -> values.length == 2)
                        .forEach(values -> data.add(new String[]{values[0].trim(), values[1].trim()}));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error leyendo CSV: " + resourcePath, e);
        }

        return data;
    }
}
