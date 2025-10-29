package university_project;


import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class DepartmentTest {
    
    public void getDepartments() {
        DatabaseConnection conn = new DatabaseConnection();
        
        String query = "select dept_name, building, budget " +
                "from department";
        
        try(Statement stmt = conn.getConnection().createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            
            while(rs.next()) {
                String department = rs.getString("dept_name");
                String building = rs.getString("building");
                double budget = rs.getDouble("budget");
                
                System.out.println(department + " " + building + 
                        " " + budget);
            }
            
        } catch(SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
}