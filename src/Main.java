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
        // um.DeleteUser();

        MovieManagement mm = new MovieManagement();
        // mm.LoginAdmin();
        // mm.movieAdd();
        // mm.disMov();
        // mm.updateMovie();
        // mm.SearchMov();
        // mm.DeleteMov();

        TheatreManagement obj = new TheatreManagement();
        // obj.AddThea();
        // obj.SearchThea();
        // obj.ViewThea();
        // obj.DelThea();
        // obj.UpdateTheatre();

        ScreenManagement sm = new ScreenManagement();
        sm.AddScreen();
        sm.ViewScreen();
        sm.UpdateScreen();
        sm.DelScr();


    }
    
}
//javac -cp "lib/*" -d out src/*.java
//java -cp "out;lib/*" Main