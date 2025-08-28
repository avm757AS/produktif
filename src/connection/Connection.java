
package connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Connection {
    private static java.sql.Connection conn;
    private static Statement stm;
    private static ResultSet rs;
    
    public static java.sql.Connection getConn(){
        String dbUsername = "root";
        String dbPassword = "";
        String dbName = "alesha_laundry";
        try{
            conn = DriverManager.getConnection("jdbc:mysql://localhost/"+ dbName, dbUsername, dbPassword);
        }catch(SQLException e){
            System.out.println("Error " + e.toString());
        }
        return conn;
    }
    
    public static ResultSet getData(String query){
        try{
            stm = getConn().createStatement();
            rs = stm.executeQuery(query);
        }catch(SQLException e){
            System.out.println("Error " + e.toString());
        }
        
        return rs;
    }
}
