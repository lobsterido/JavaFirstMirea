package ru.mirea.task21.opt4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class Task21_4 {
    public static List<String> listDirectory(String path) throws IOException {
        List<String> entries = new ArrayList<>();
        try (Stream<Path> stream = Files.list(Paths.get(path))) {
            stream.forEach(entry -> entries.add(entry.toString()));
        }
        Collections.sort(entries);
        return entries;
    }

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : ".";
        try {
            List<String> entries = listDirectory(path);
            System.out.println("Всего элементов: " + entries.size());
            for (int i = 0; i < entries.size() && i < 5; i++) {
                System.out.println(entries.get(i));
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать каталог: " + e.getMessage());
        }
    }
}
