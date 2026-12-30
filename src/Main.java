import java.sql.*;
import java.util.Scanner;
class Main
{
    Scanner sc = new Scanner(System.in);
    UserManagement UM = new UserManagement();
    MovieManagement MM = new MovieManagement(sc);
    ShowManagement SM = new ShowManagement();
    ScreenManagement SMM = new ScreenManagement();
    TicketBooking TB = new TicketBooking();
    TheatreManagement TM = new TheatreManagement();
    SeatManagement SMT = new SeatManagement();
    

    public void main(String[] args) throws SQLException
    {
        int mainchoice;
        do 
        {
        System.out.println("==========Movie Ticket Management System==========");
        System.out.println("1.User Registration");
        System.out.println("2.User Login");
        System.out.println("3.Admin Login");
        System.out.println("4.Exit");
        System.out.print("Enter your choice:-");
        mainchoice = sc.nextInt();
        sc.nextLine();
        System.out.println();

        switch (mainchoice)
        {
            case 1:
                UM.UserRegis();
                System.out.println(); 
                break;

            case 2: 
                if(UM.Login())
                {
                System.out.println();
                UserMenu();
                System.out.println();
                }
                break;

            case 3:
                if(MM.LoginAdmin())
                {
                System.out.println();
                AdminMenu();
                System.out.println();
                }
                break;

            case 4:
                System.out.println("Thankyou");
                System.out.println();
                break;

            default:
                System.out.println("INVALID CHOICE!!");
                System.out.println();
                break;
        }
        } while (mainchoice!=4);
    }

    public void UserMenu() throws SQLException
    {
        int userchoice;
        do
        {
        System.out.println("==========User Menu==========");
        System.out.println("1.View Movies");
        System.out.println("2.Book Ticket");
        System.out.println("3.View Ticket Details");
        System.out.println("4.Booking History");
        System.out.println("5.Update Profile");
        System.out.println("6.View User Details");
        System.out.println("7. Delete Profile");
        System.out.println("8.Logout");
        System.out.print("Enter your choice:-");
        userchoice = sc.nextInt();
        sc.nextLine();
        System.out.println();

        switch (userchoice) 
        {
            case 1:
                MM.disMov();
                System.out.println();
                break;

            case 2:
                TB.ticketbook();
                System.out.println();
                break;

            case 3:
                TB.DisplayTic();
                System.out.println();
                break;
            
            case 4:
                TB.BookHis();
                System.out.println();
                break;

            case 5:
                UM.UpdateUser();
                System.out.println();
                break;

            case 6:
                UM.ViewUser();
                System.out.println();
                break;

            case 7:
                UM.DeleteUser();
                System.out.println();
                break;

            case 8:
                System.out.println("Logged out successfully!");
                System.out.println();
                break;

            default:
                System.out.println("INVALID CHOICE!!");
                System.out.println();
                break;
        }
        }while(userchoice!=8);
    }

    public void AdminMenu() throws SQLException
    {
        int adminchoice;
        do
        {
            System.out.println("==========Admin Menu==========");
            System.out.println("1.Movie Management");
            System.out.println("2.Theatre Management");
            System.out.println("3.Screen Management");
            System.out.println("4.Show Management");
            System.out.println("5.Seat Management");
            System.out.println("6.Logout");
            System.out.print("Enter your choice:-");
            adminchoice = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (adminchoice) 
            {
                case 1:
                    MovieMenu();
                    System.out.println();
                    break;

                case 2:
                    TheatreMenu();
                    System.out.println();
                    break;

                case 3:
                    ScreenMenu();
                    System.out.println();
                    break;

                case 4:
                    ShowMenu();
                    System.out.println();
                    break;

                case 5:
                    SeatMenu();
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Logged out successfully!!");
                    System.out.println();
                    break;
            
                default:
                    System.out.println("INVALID CHOICE!!");
                    System.out.println();
                    break;
            }
        }while(adminchoice!=6);

    }

    public void MovieMenu() throws SQLException
    {
        int moviechoice;
        do
        {
        System.out.println("==========Movie Menu==========");
        System.out.println("1.Add Movie");
        System.out.println("2.View Movies");
        System.out.println("3.Search Movie");
        System.out.println("4.Update Movie Details");
        System.out.println("5.Delete Movie");
        System.out.println("6.Return To Admin Menu");
        System.out.print("Enter your choice:-");
        moviechoice = sc.nextInt();
        sc.nextLine();
    
        System.out.println();

        switch (moviechoice) 
        {
            case 1:
                MM.movieAdd();
                System.out.println();
                break;

            case 2:
                MM.disMov();
                System.out.println();
                break;

            case 3:
                MM.SearchMov();
                System.out.println();
                break;

            case 4:
                MM.updateMovie();
                System.out.println();
                break;
            
            case 5:
                MM.DeleteMov();
                System.out.println();
                break;

            case 6:
                System.out.println("Returning to Admin Menu.........");
                System.out.println();
                break;
        
            default:
                System.out.println("INVALID CHOICE!!!");
                break;
        }
        }while(moviechoice!=6);
    }

    public void TheatreMenu() throws SQLException
    {
        int theatrechoice;
        do
        {
        System.out.println("==========Theatre Menu==========");
        System.out.println("1.Add Theatre");
        System.out.println("2.Search Theatre");
        System.out.println("3.View Theatres");
        System.out.println("4.Update Theatre Details");
        System.out.println("5.Delete Theatre");
        System.out.println("6.Return To Admin Menu");
        System.out.print("Enter your choice:-");
        theatrechoice = sc.nextInt();
        sc.nextLine();
        System.out.println();

        switch (theatrechoice) 
        {
            case 1:
                TM.AddThea();
                System.out.println();
                break;

            case 2:
                TM.SearchThea();
                System.out.println();
                break;

            case 3:
                TM.ViewThea();
                System.out.println();
                break;

            case 4:
                TM.UpdateTheatre();
                System.out.println();
                break;

            case 5:
                TM.DelThea();
                System.out.println();
                break;
            
            case 6:
                System.out.println("Returning to Admin Menu....");
                System.out.println();
                break;
        
            default:
                System.out.println("INVALID CHOICE!!!");
                System.out.println();
                break;
        }
        }while(theatrechoice!=6);
    }

    public void ScreenMenu() throws SQLException
    {
        int screenchoice;
        do
        {
            System.out.println("==========Screen Menu==========");
            System.out.println("1.Add Screen");
            System.out.println("2.View Available Screen");
            System.out.println("3.Update Screen Details");
            System.out.println("4.Delete Screen");
            System.out.println("5.Return To Admin Menu");
            System.out.print("Enter your choice:-");
            screenchoice = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (screenchoice) 
            {
                case 1:
                    SMM.AddScreen();
                    System.out.println();
                    break;

                case 2:
                    SMM.ViewScreen();
                    System.out.println();
                    break;

                case 3:
                    SMM.UpdateScreen();
                    System.out.println();
                    break;

                case 4:
                    SMM.DelScr();
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Returning to Admin Menu...");
                    System.out.println();
                    break;
            
                default:
                    System.out.println("INVALID CHOICE!!");
                    System.out.println();
                    break;
            }
        }while(screenchoice!=5);
    }

    public void ShowMenu() throws SQLException
    {
        int showchoice;
        do
        {
        System.out.println("==========Show Menu==========");
        System.out.println("1.Add Show");
        System.out.println("2.View Shows");
        System.out.println("3.Search Show");
        System.out.println("4.Update Show Details");
        System.out.println("5.Delete Show");
        System.out.println("6.Return To Admin Menu");
        System.out.print("Enter your choice:-");
        showchoice = sc.nextInt();
        sc.nextLine();
        System.out.println();

        switch (showchoice) 
        {
            case 1:
                SM.AddShow();
                System.out.println();
                break;

            case 2:
                SM.viewShow();
                System.out.println();
                break;

            case 3:
                SM.SearchShow();
                System.out.println();
                break;

            case 4:
                SM.updateShow();
                System.out.println();
                break;

            case 5:
                SM.DelShow();
                System.out.println();
                break;

            case 6:
                System.out.println("Returning To Admin Menu....");
                System.out.println();
                break;       
        
            default:
                System.out.println("INVALID CHOICE!!");
                System.out.println();
                break;
        }
        }while(showchoice!=6);
    }

    public void SeatMenu() throws SQLException
    {
        int seatchoice;
        do
        {
        System.out.println("==========Seat Menu==========");
        System.out.println("1.Create Seat Layout");
        System.out.println("2.View Seat Layout");
        System.out.println("3.View Booking Status");
        System.out.println("4.Return To Admin Menu");
        System.out.print("Enter your choice:-");
        seatchoice = sc.nextInt();
        sc.nextLine();
        System.out.println();

        switch (seatchoice) 
        {
            case 1:
                SMT.seatlay();
                System.out.println();
                break;

            case 2:
                SMT.viewlay();
                System.out.println();
                break;

            case 3:
                SMT.viewAval();
                System.out.println();
                break;

            case 4:
                System.out.println("Returning To Admin Menu...");
                System.out.println();
                break;

        
            default:
                System.out.println("INVALID CHOICE!!");
                System.out.println();
                break;
        }
        }while(seatchoice!=4);
    }
}
