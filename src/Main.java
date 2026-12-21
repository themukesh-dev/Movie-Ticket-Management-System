import java.sql.*;
class Main
{
    public void main(String[] args) throws SQLException
    {
        UserManagement um = new UserManagement();
        // um.UserRegis();
        // System.out.println();
        // um.ViewUser();
        // System.out.println();
        // um.Login();
        // um.UpdateUser();
        um.DeleteUser();

    }
    
}
//javac -cp "lib/*" -d out src/*.java
//java -cp "out;lib/*" Main