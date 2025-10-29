/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package university_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    private Connection conn;
    private String dbms;
    private String dbName;
    private String userName;
    private String password;
    private String serverName;
    private int portNumber;
    
    public DatabaseConnection() {
        this.conn = null;
        this.dbms = "mysql";
        this.dbName = "university_db";
        this.serverName = "localhost";
        this.userName = "root";
        this.password = "admin"; // or admin
        this.portNumber = 3306;
        
    }
    
    
    public Connection getConnection() {
        
        try {
            Properties connectionProps = new Properties();
            connectionProps.put("user", this.userName);
            connectionProps.put("password", this.password);
            
            conn = DriverManager.getConnection(
                   "jdbc:" + this.dbms + "://" +
                   this.serverName +
                   ":" + this.portNumber + "/" +
                   this.dbName,
                   connectionProps); 
            
            //System.out.println("Connected to database");
            
            return conn;
        } catch(SQLException ex) {
            System.out.println(ex.getMessage());
            return null;
        }
        
        
    }    
}
