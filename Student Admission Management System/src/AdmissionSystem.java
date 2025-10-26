// You are using Java
import java.sql.*;
import java.io.FileWriter;

public class AdmissionSystem {

    // Register student
    public void registerStudent(Student s) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO Students(name,email,marks,course_applied) VALUES(?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, s.name);
            ps.setString(2, s.email);
            ps.setFloat(3, s.marks);
            ps.setString(4, s.courseApplied);
            ps.executeUpdate();
            System.out.println("✅ Student registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add course
    public void addCourse(Course c) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO Courses(course_name,cutoff) VALUES(?,?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, c.name);
            ps.setFloat(2, c.cutoff);
            ps.executeUpdate();
            System.out.println("✅ Course added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Generate merit-based admission list
    public void generateAdmissionList() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT s.student_id, s.name, s.marks, s.course_applied, c.cutoff " +
                    "FROM Students s JOIN Courses c ON s.course_applied=c.course_name";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            FileWriter csv = new FileWriter("admission_list.csv");
            csv.write("Student_ID,Name,Marks,Course,Status\n");

            while (rs.next()) {
                String status = rs.getFloat("marks") >= rs.getFloat("cutoff") ? "Approved" : "Rejected";

                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO Applications(student_id,status) VALUES(?,?)");
                ps.setInt(1, rs.getInt("student_id"));
                ps.setString(2, status);
                ps.executeUpdate();

                csv.write(rs.getInt("student_id") + "," +
                        rs.getString("name") + "," +
                        rs.getFloat("marks") + "," +
                        rs.getString("course_applied") + "," +
                        status + "\n");
            }

            csv.close();
            System.out.println("📄 Admission list generated (admission_list.csv)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display admission status
    public void showApplications() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT a.app_id, s.name, s.course_applied, a.status " +
                    "FROM Applications a JOIN Students s ON a.student_id=s.student_id";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Admission Results ---");
            while (rs.next()) {
                System.out.println("App ID: " + rs.getInt("app_id") +
                        " | Name: " + rs.getString("name") +
                        " | Course: " + rs.getString("course_applied") +
                        " | Status: " + rs.getString("status"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
