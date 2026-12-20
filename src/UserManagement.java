import java.sql.SQLException;
import java.util.Scanner;

public class UserManagement
{
    String name;
    int age;
    String gender;
    String no;
    String userName;
    Scanner sc = new Scanner(System.in);
    
    public void UserRegis() throws SQLException
    {
        System.out.println("==========User Registration==========");
        System.out.print("Enter your name:- ");
        name = sc.nextLine();
        System.out.print("Enter your age:-");
        age = sc.nextInt();
        System.out.print("Enter your gender(Male/Female/Others):- ");
        gender = sc.next();
        System.out.print("Enter your contact number:-");
        no = sc.next();
        UserDAO obj = new UserDAO();
        obj.UserRegis(name,age,gender,no);
    }

    public void ViewUser()
    {
        System.out.println("==========User Details==========");
        System.out.print("Enter your username:- ");
        userName = sc.next();

    }
    
}