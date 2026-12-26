import java.sql.*;

public class JdbcUtil {

  static {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
      throw new ExceptionInInitializerError(e);
    }
  }

  public static Connection getConnection() throws SQLException {
    String url = "jdbc:mysql://localhost:3306/jdbclearning ";
    String username = "root";
    String password = "ultimate";
    return DriverManager.getConnection(url, username, password);
  }

  public static void closeConnection(Connection c, PreparedStatement p) throws SQLException {
    p.close();
    c.close();
  }
}
