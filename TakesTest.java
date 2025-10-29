package university_project;


import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class TakesTest {
    
    public void getTakes() {
        DatabaseConnection conn = new DatabaseConnection();
        
        String query = "select course_id, sec_id, semester, year" +
                "from takes";
        
        try(Statement stmt = conn.getConnection().createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            
            while(rs.next()) {
                int course_id = rs.getInt("Course ID");
                int sec_id = rs.getInt("Section ID");
                String semester = rs.getString("Semester");
                int year = rs.getInt("Year");
                
                System.out.println(course_id + " " + sec_id + 
                        " " + semester + " " + year);
            }
            
        } catch(SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
}