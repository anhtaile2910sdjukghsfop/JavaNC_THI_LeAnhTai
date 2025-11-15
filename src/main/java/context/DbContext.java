package context;
import java.sql.*;

public class DbContext {
    
    private final String serverName = "localhost\\SQLEXPRESS"; // Thêm instance name
    private final String dbName = "ShopDB";
    private final String portNumber = "1433";  
    private final String userID = "1234";
    private final String password = "1234"; //thay đổi mật khẩu phù hợp (nếu cần)
    
    public Connection getConnection()
    {
        Connection conn=null;
        try{ 
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //b2. dinh nghia chuoi ket noi URL
            String url = "jdbc:sqlserver://" + serverName + ":" + portNumber + ";databaseName=" + dbName + ";encrypt=false;trustServerCertificate=true";
            //b3.Thiet lap ket noi
            conn = DriverManager.getConnection(url,userID,password);
            System.out.println("Ket noi thanh cong den database: " + dbName);
        }catch(Exception ex){
            System.out.println("Error ket noi database: " + ex.toString());
            ex.printStackTrace();
        }
        return conn;
    }
    
    public static void main(String[] args)
    {
        System.out.println("Ket Qua ket noi:" + new DbContext().getConnection());
    }
}
