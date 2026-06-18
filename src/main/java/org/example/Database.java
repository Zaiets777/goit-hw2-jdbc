package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final Database INSTANCE = new Database();
    private Connection connection;

    private Database() {
        try {
            // Підключаємося до файлової БД H2. Файл бази створиться в корені проєкту.
            String dbUrl = "jdbc:h2:./testdb";
            String user = "sa";
            String password = "";

            connection = DriverManager.getConnection(dbUrl, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Помилка підключення до бази даних", e);
        }
    }

    public static Database getInstance() {
        return INSTANCE;
    }

    public Connection getConnection() {
        return connection;
    }
}