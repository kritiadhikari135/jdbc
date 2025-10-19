import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class App{
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/crud";
        String user = "postgres";
        String password = "1234";

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            if(conn != null){
                System.out.println("connected to database");

            }

            
        } catch (SQLException e) {
            System.out.println("Connection failed" + e.getMessage());
        }catch (ClassNotFoundException e){
            System.out.print("postgresql driver not found!" + e.getMessage());
        }
    }
}