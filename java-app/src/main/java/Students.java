import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class Students {
    public record Student(String name, double grade) {}

    public static void addStudent(Connection conn, String name, double grade) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO students (name, grade) VALUES (?, ?);")) {
            stmt.setString(1, name);
            stmt.setDouble(2, grade);
            stmt.executeUpdate();
        }
    }

    public static Optional<Student> getStudent(Connection conn, String name) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT name, grade FROM students WHERE name = ?;")) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                return Optional.of(new Student(rs.getString("name"), rs.getDouble("grade")));
            }
        }
    }

    public static double averageGrade(Connection conn) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement("SELECT AVG(grade) FROM students;");
             ResultSet rs = stmt.executeQuery()) {
            rs.next();
            return rs.getDouble(1);
        }
    }
}
