package hard.task;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws SQLException {
        try (var connection = DriverManager.getConnection("jdbc:h2:mem:course18hard");
             var statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE employee (id INT PRIMARY KEY, name VARCHAR(50) NOT NULL)");
            statement.executeUpdate("INSERT INTO employee VALUES (1, 'Иванов'), (2, 'Петров'), (3, 'Сидоров')");
            showRows(statement, "SELECT id, name FROM employee WHERE name = 'Петров'");
            statement.executeUpdate("UPDATE employee SET name = 'Маяковский' WHERE id = 1");
            statement.executeUpdate("DELETE FROM employee WHERE name = 'Сидоров'");
            showRows(statement, "SELECT id, name FROM employee ORDER BY id");
        }
    }

    private static void showRows(Statement statement, String sql) throws SQLException {
        try (var rows = statement.executeQuery(sql)) {
            while (rows.next()) {
                System.out.printf("%d %s%n", rows.getInt("id"), rows.getString("name"));
            }
        }
    }
}
