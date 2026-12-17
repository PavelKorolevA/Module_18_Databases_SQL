package middle.task;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws IOException, SQLException {
        try (var connection = DriverManager.getConnection("jdbc:h2:mem:course18");
             var statement = connection.createStatement()) {
            for (String file : new String[]{"schema", "data"}) {
                for (String sql : readSql(file).split(";")) {
                    if (!sql.isBlank()) {
                        statement.executeUpdate(sql);
                    }
                }
            }

            String[] queries = {"artist-2", "album-counts", "artist-11", "albums-and-authors",
                    "employees-with-cars", "employees-and-cars", "bmw-owners"};
            for (String name : queries) {
                System.out.println("[" + name + "]");
                try (var rows = statement.executeQuery(readSql(name))) {
                    int columns = rows.getMetaData().getColumnCount();
                    while (rows.next()) {
                        String[] values = new String[columns];
                        for (int i = 0; i < columns; i++) {
                            String value = rows.getString(i + 1);
                            values[i] = value == null ? "—" : value;
                        }
                        System.out.println(String.join(" | ", values));
                    }
                }
            }
        }
    }

    private static String readSql(String name) throws IOException {
        try (var input = Main.class.getResourceAsStream("/sql/" + name + ".sql")) {
            if (input == null) {
                throw new IOException("Не найден SQL-запрос: " + name);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
