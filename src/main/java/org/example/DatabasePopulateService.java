package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Statement;

public class DatabasePopulateService {
    public static void main(String[] args) {
        try {
            // Читаємо файл populate_db.sql
            String sql = Files.readString(Path.of("sql/populate_db.sql"));

            // Отримуємо з'єднання
            Connection connection = Database.getInstance().getConnection();

            // Виконуємо запит
            try (Statement statement = connection.createStatement()) {
                statement.execute(sql);
                System.out.println("Data inserted successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}