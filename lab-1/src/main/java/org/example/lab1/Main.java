package org.example.lab1;

import org.example.lab1.service.GenderGrouperService;
import org.example.lab1.repository.CharacterFileRepository;

import java.nio.file.Path;
import java.util.List;
import java.io.UncheckedIOException;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("lab-1", "src", "main", "resources", "characters.csv");
        Path outputPath = Path.of("lab-1", "data", "grouped-by-gender.txt");

        CharacterFileRepository repository = new CharacterFileRepository();
        GenderGrouperService grouper = new GenderGrouperService();

        try {
            List<String[]> characters = repository.readCharacters(path);

            for (String[] character : characters) {
                String name = character[1];
                String gender = character[5];

                grouper.addCharacter(name, gender);
            }
        } catch (UncheckedIOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        try {
            repository.writeGroups(outputPath, grouper.getGroups());
        } catch (UncheckedIOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
            return;
        }


        System.out.println("Результат записан в файл");
    }
}
