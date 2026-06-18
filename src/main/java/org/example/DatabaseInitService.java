package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitService {
    public static void main(String[] args) {
        try {
            // Читаємо файл init_db.sql
            String sql = Files.readString(Path.of("sql/init_db.sql"));

            // Отримуємо з'єднання з нашого класу Database
            Connection connection = Database.getInstance().getConnection();

            // Виконуємо запит
            try (Statement statement = connection.createStatement()) {
                statement.execute(sql);
                System.out.println("Таблиці успішно створені!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}