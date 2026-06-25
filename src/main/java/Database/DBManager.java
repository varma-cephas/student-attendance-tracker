package Database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBManager {
    private static final String URL = "jdbc:sqlite:attendance_tracker";

    public  static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL);
    }

    public static void initDB(){
        String createTable = """
                CREATE TABLE IF NOT EXISTS students(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER NOT NULL,
                    grade INTEGER NOT NULL,
                    isPresent BOOLEAN NOT NULL
                );
                """;

        try(Connection connec = getConnection();
            Statement stmt = connec.createStatement()) {
            stmt.execute(createTable);
            System.out.println("DB initialized.");
        } catch (SQLException e){
            System.err.println("Init failed: "+ e);
        }
    }
}
