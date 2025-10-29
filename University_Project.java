/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package university_project;

/**
 *
 * @author COM-A
 */
public class University_Project {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DatabaseConnection db = new DatabaseConnection();
        db.getConnection();

        //DepartmentTest department = new DepartmentTest();
        //department.getDepartments();
        
        Department department = new Department();
        department.setVisible(true);

        Instructor instructor = new Instructor();
        instructor.setVisible(true);

        //Takes takes = new Takes();
        //takes.setVisible(true);
        //Course course = new Course();
        //course.setVisible(true);
    }

}
