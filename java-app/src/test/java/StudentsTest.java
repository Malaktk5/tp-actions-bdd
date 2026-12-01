import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentsTest {
    private Connection conn;

    @BeforeEach
    void setUp() throws SQLException {
        conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/tp", "postgres", "postgres");
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("TRUNCATE TABLE students RESTART IDENTITY;");
        }
    }

    @AfterEach
    void tearDown() throws SQLException {
        if (conn != null) {
            conn.close();
        }
    }

    @Test
    void testAddAndGetStudent() throws SQLException {
        Students.addStudent(conn, "Amel", 15);
        Optional<Students.Student> student = Students.getStudent(conn, "Amel");
        assertTrue(student.isPresent());
        assertEquals("Amel", student.get().name());
        assertEquals(15.0, student.get().grade());
    }

    @Test
    void testGetNonexistentStudent() throws SQLException {
        Optional<Students.Student> student = Students.getStudent(conn, "Inconnu");
        assertEquals(Optional.empty(), student);
    }

    @Test
    void testAverageGrade() throws SQLException {
        Students.addStudent(conn, "Amel", 10);
        Students.addStudent(conn, "Karim", 14);
        assertEquals(12.0, Students.averageGrade(conn));
    }
}
