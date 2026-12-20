import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;

public class DbConnection 
{
    public static Connection getConnection() throws SQLException
    {
        Dotenv dotenv = Dotenv.load();
        
        String url = dotenv.get("DB_URL");
        String username = dotenv.get("DB_USERNAME");
        String password = dotenv.get("DB_PASSWORD");

        return DriverManager.getConnection(url,username,password);

    }
    
}