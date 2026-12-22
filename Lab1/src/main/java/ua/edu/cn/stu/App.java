
package ua.edu.cn.stu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.TimeZone;

public class App {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/postgres";

    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    public static void main(String[] args) {

        TimeZone.setDefault(TimeZone.getTimeZone("Europe/Kyiv"));
        
        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Connection to PostgreSQL successful!");

            String createTable = """
                    CREATE TABLE IF NOT EXISTS lab1_test (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL
                    )
                    """;

            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate(createTable);
            }

            String insertSql =
                    "INSERT INTO lab1_test (name) VALUES (?)";

            try (PreparedStatement statement =
                         connection.prepareStatement(insertSql)) {

                statement.setString(1, "Laboratory Work 1");
                statement.executeUpdate();
            }

            System.out.println("Record inserted successfully!");

            String selectSql = "SELECT * FROM lab1_test";

            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(selectSql)) {

                System.out.println("Records in database:");

                while (result.next()) {
                    System.out.println(
                            "ID: " + result.getInt("id")
                            + ", Name: " + result.getString("name")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Database connection error:");
            e.printStackTrace();
        }
    }
}

