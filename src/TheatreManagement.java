import java.sql.*;
import java.util.Scanner;
class TheatreManagement 
{
    Scanner sc = new Scanner(System.in);
    String TheatreName;
    String loc;
    String city;
    TheatreDAO obj = new TheatreDAO();

    public void AddThea() throws SQLException
    {
        System.out.println("==========Add Theatre==========");
        System.out.print("Enter theatre name:- ");
        TheatreName = sc.nextLine();
        System.out.print("Enter address:- ");
        loc = sc.nextLine();
        System.out.print("Enter city:- ");
        city = sc.nextLine();
        obj.AddThea(TheatreName, loc, city);
    }

    public void SearchThea() throws SQLException
    {
        String scr;
        String scrV;
        int choice;
        System.out.println("==========Search Theatre----------");
        System.out.println("1.Using Theatre Name");
        System.out.println("2.Using City");
        System.out.print("Enter choice:-");
        choice=sc.nextInt();
        sc.nextLine();

        switch (choice) 
        {
            case 1:
                System.out.print("Enter Theatre Name:- ");
                scrV = sc.nextLine();
                scr="theatre_name";
                obj.SearchThea(scr, scrV);
                break;

            case 2:
                System.out.print("Enter City:- ");
                scrV = sc.nextLine();
                scr="city";
                obj.SearchThea(scr, scrV);
                break;
        
            default:
                System.out.println("INVALID CHOICE");
                break;
        }  
    }

    public void ViewThea() throws SQLException
    {
        System.out.println("==========List of all Theatres==========");
        obj.ViewThea();
    }

    public void DelThea() throws SQLException
    {
        System.out.println("==========Delete Theatre==========");
        System.out.print("Enter Theatre Name:- ");
        TheatreName = sc.nextLine();
        obj.DelThea(TheatreName);

    }

    public void UpdateTheatre() throws SQLException
    {
        String scr;
        String scrV;
        int choice;
        System.out.println("==========Update Theatre Details==========");
        System.out.print("Enter theatre name:- ");
        TheatreName = sc.nextLine();
        System.out.println("1.Theatre Name");
        System.out.println("2.Locaton");
        System.out.println("3.City");
        System.out.print("Enter your choice:- ");
        choice = sc.nextInt();
        sc.nextLine();
        switch (choice) 
        {
            case 1:
                System.out.print("Enter Theatre Name:- ");
                scrV = sc.nextLine();
                scr="theatre_name";
                obj.UpdateTheatre(scr, scrV, TheatreName);
                break;

            case 2:
                System.out.print("Enter Location:- ");
                scrV = sc.nextLine();
                scr="location";
                obj.UpdateTheatre(scr, scrV, TheatreName);
                break;

            case 3:
                System.out.print("Enter City:- ");
                scrV = sc.nextLine();
                scr="city";
                obj.UpdateTheatre(scr, scrV, TheatreName);
                break;
        
            default:
                System.out.println("INVALID CHOICE");
                break;
        }
    }
}
