package university_project;


import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class InstructorTest {
    
    public void getInstructors() {
        DatabaseConnection conn = new DatabaseConnection();
        
        String query = "select ID, name, dept_name, salary" +
                "from instructor";
        
        try(Statement stmt = conn.getConnection().createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            
            while(rs.next()) {
                int ID = rs.getInt("ID");
                String name = rs.getString("name");
                String dept_name = rs.getString("dept_name");
                double salary = rs.getDouble("salary");
                
                System.out.println(ID + " " + name + 
                        " " + dept_name + " " + salary);
            }
            
        } catch(SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
}