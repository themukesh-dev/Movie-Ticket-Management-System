import java.sql.SQLException;
import java.util.Scanner;

public class UserManagement
{
    String name;
    String age;
    String gender;
    String no;
    String userName;
    String pass;
    UserDAO obj = new UserDAO();
    Scanner sc = new Scanner(System.in);
    
    public void UserRegis() throws SQLException
    {
        System.out.println("==========User Registration==========");
        System.out.print("Enter your name:- ");
        name = sc.nextLine();
        System.out.print("Enter your age:-");
        age = sc.next();
        System.out.print("Enter your gender(Male/Female/Others):- ");
        gender = sc.next();
        System.out.print("Enter your contact number:-");
        no = sc.next();
        System.out.print("Create password:- ");
        pass = sc.next();
        obj.UserRegis(name,age,gender,no,pass);
        
    }

    public void ViewUser() throws SQLException
    {
        System.out.println("==========User Details==========");
        System.out.print("Enter your username:- ");
        userName = sc.next();

    
        obj.ViewUser(userName);

    }

    public boolean Login() throws SQLException
    {
        System.out.println("==========User Login==========");
        System.out.print("Enter username:- ");
        userName = sc.next();
        System.out.print("Enter password:- ");
        pass = sc.next();
        return obj.Login(userName, pass);
        
    }
    
    public void UpdateUser() throws SQLException
    {
        String update;
        String WUpdate;
        
        
        int choice;
        System.out.println("==========Update User Details==========");
        System.out.print("Enter username:- ");
        userName = sc.next();
        System.out.println("1.Name");
        System.out.println("2.Age");
        System.out.println("3.Gender");
        System.out.println("4.Contact number");
        System.out.println("5.Username");
        System.out.println("6.Password");
        System.out.print("Enter your choice:- ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) 
        {
            case 1:                
                System.out.print("Enter your new name:- ");
                update = sc.nextLine();
                WUpdate="name";
                obj.UpdateUser(WUpdate,update,userName);
                break;
            
            case 2:
                System.out.print("Enter your new age:- ");
                update = sc.nextLine();
                WUpdate="age";
                obj.UpdateUser(WUpdate,update,userName);
                break;

            case 3:                
                System.out.print("Enter your new gender:- ");
                update = sc.nextLine();
                WUpdate="gender";
                obj.UpdateUser(WUpdate,update,userName);
                break;

            case 4:
                
                System.out.print("Enter your new contact number:- ");
                update = sc.nextLine();
                WUpdate="phone_no";
                obj.UpdateUser(WUpdate,update,userName);
                break;

            case 5:
                
                System.out.print("Enter your new username:- ");
                update = sc.nextLine();
                WUpdate="userName";
                obj.UpdateUser(WUpdate,update,userName);
                break;

            case 6:
                
                System.out.print("Enter your new password:- ");
                update = sc.nextLine();
                WUpdate="passWord";
                obj.UpdateUser(WUpdate,update,userName);
                break;
        
            
            default:
                System.out.println("INVALID CHOICE");
                break;
        }
    }

    public void DeleteUser() throws SQLException
    {
        System.out.println("==========Delete user----------");
        System.out.print("Enter username:- ");
        userName = sc.next();
        obj.DeleteUser(userName);


    }
}