package Student;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import static Database.DBManager.getConnection;

public class ManageStudent {
    public static ArrayList<String> students = new ArrayList<>();
    public static void createStudent(Student student){
        String sql = "INSERT INTO students(name, age, grade, isPresent) VALUES(?, ?, ?, ?)";
        try(Connection connec = getConnection();
            PreparedStatement stmt = connec.prepareStatement(sql) ) {
            stmt.setString(1, student.getName());
            stmt.setInt(2, student.getAge());
            stmt.setString(3, student.getGrade());
            stmt.setBoolean(4, student.isPresent());
            stmt.executeUpdate();
            System.out.println("student added.");
        } catch (SQLException e){
            System.err.println("adding student failed: "+ e);
        }
    }

    public static void getAllStudents(){
        String sql = "SELECT * FROM students";
        try(Connection connec = getConnection();
            PreparedStatement pStmt = connec.prepareStatement(sql);
            ResultSet rs = pStmt.executeQuery();
        ){
            while (rs.next()){
                String s = rs.getString("name");
                students.add(s);
            }
        } catch(SQLException e){
            System.err.println("Viewing students failed: "+e);
        }
    }

    public static void markPresent(String name, boolean isPresent){
        String sql = "UPDATE students SET isPresent=? WHERE name=?";

        try(Connection connec = getConnection();
            PreparedStatement pStmt = connec.prepareStatement(sql);
        ){
            pStmt.setBoolean(1, isPresent);
            pStmt.setString(2, name);
            pStmt.executeUpdate();
        } catch(SQLException e){
            System.err.println("Error marking present: "+e);
        }
    }

    public static int countPresentStudents(){
        String sql = "SELECT COUNT(*) FROM students WHERE isPresent IS 1";
        int count = 0;
        try(Connection connec = getConnection();
            PreparedStatement stmt = connec.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
        ){
            rs.next();
            count = rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error counting present students " + e);
        }
        return count;
    }

    public static void displayAllStudentsWithAttendanceStatus(){
        String sql = "SELECT * FROM students";

        try(Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        ){
            while (rs.next()){
                String name  = rs.getString("name");
                boolean present = rs.getBoolean("isPresent");
                String isPresent = present ? "Present" : "Absent";
                System.out.printf("%s is %s \n", name, isPresent);
            }
        } catch (SQLException e) {
            System.err.println("There was an error getting students");
        }
    }
}
