package employee.managemnet.system;

import java.sql.*;

public class Conn {
    Connection conn;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employeemanagementsystem", 
                "root", 
                //user name of your database
            );
            s = conn.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

   

