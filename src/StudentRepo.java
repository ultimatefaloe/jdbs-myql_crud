import java.sql.*;
import java.util.*;

public class StudentRepo {
  private final Connection c;

  public StudentRepo() throws SQLException {
    this.c = JdbcUtil.getConnection();
  }

  public List<StudentData> listAll() throws SQLException {
    String sql = "SELECT id, name, age, city FROM student";
    List<StudentData> result = new ArrayList<>();

    try (PreparedStatement ps = c.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

      while (rs.next()) {
        result.add(new StudentData(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getInt("age"),
            rs.getString("city")));
      }
    }
    return result;
  }

  public Optional<StudentData> getStudentById(int id) throws SQLException {
    String sql = "SELECT id, name, age, city FROM student WHERE id = ?";

    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          return Optional.of(new StudentData(
              rs.getInt("id"),
              rs.getString("name"),
              rs.getInt("age"),
              rs.getString("city")));
        }
      }
    }
    return Optional.empty();
  }

  public int add(StudentData data) throws SQLException {
    String sql = "INSERT INTO student(id, name, age, city) VALUES (?, ?, ?, ?)";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, data.id);
      ps.setString(2, data.name);
      ps.setInt(3, data.age);
      ps.setString(4, data.city);
      return ps.executeUpdate();
    }
  }

  public int update(StudentData data) throws SQLException {
    String sql = "UPDATE student SET name = ?, age = ?, city = ? WHERE id = ?";
    Optional<StudentData> s = getStudentById(data.id);
    if (s.isPresent()) {
      try (PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, data.name != null ? data.name :  s.get().name);
        ps.setInt(2, data.age != 0 ? data.age : s.get().age);
        ps.setString(3, data.city != null ? data.city : s.get().city);
        ps.setInt(4, data.id != 0 ? data.id : s.get().id);
        return ps.executeUpdate();
      }
    }
    System.out.println("Student with id " + data.id + " does not exist.");
    return 0;
  }

  public int delete(int id) throws SQLException {
    String sql = "DELETE FROM student WHERE id = ?";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      return ps.executeUpdate();
    }
  }

  public void close() throws SQLException {
    if (c != null && !c.isClosed())
      c.close();
  }
}