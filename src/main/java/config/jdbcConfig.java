package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcConfig {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres", // Базанын аты
                    "postgres", // Колдонуучунун аты
                    "1234" // Сиздин пароль
            );
        } catch (SQLException e) {
            throw new RuntimeException("Базага туташуу катасы: " + e.getMessage());
        }
    }
}

