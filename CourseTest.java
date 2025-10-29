package university_project;


import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class CourseTest {
    
    public void getCourse() {
        
        DatabaseConnection conn = new DatabaseConnection();
        
        String query = "select course_id, title, dept_name, credits" +
                "from course";
        
        try(Statement stmt = conn.getConnection().createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            
            while(rs.next()) {
                String course_id = rs.getString("Course ID");
                String title = rs.getString("Title");
                String dept_name = rs.getString("Department Name");
                double credits = rs.getDouble("credits");
                
                System.out.println(course_id + " " + title + 
                        " " + dept_name + " " + credits);
            }
            
        } catch(SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
}