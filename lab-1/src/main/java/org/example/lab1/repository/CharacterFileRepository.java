package org.example.lab1.repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CharacterFileRepository {
     public List<String[]> readCharacters(Path path) {
         List<String[]> characters = new ArrayList<>();

         try (BufferedReader reader = Files.newBufferedReader(path)) {
             reader.readLine();

             String line;
             while ((line = reader.readLine()) != null) {
                 String[] parts = line.split(",", -1);

                 if (parts.length >= 6) {
                     characters.add(parts);
                 }
             }
         } catch (IOException e) {
             System.err.println("Ошибка чтения файла:" + e.getMessage());
             throw new UncheckedIOException(e);
         }

         return characters;

     }
}
