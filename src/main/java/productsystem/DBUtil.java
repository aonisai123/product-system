package productsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:postgresql://localhost:5432/productsystem";
        String user = "postgres";
        String password = "qaz12345";

        return DriverManager.getConnection(url, user, password);
    }

}
