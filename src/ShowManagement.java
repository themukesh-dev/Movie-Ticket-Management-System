import java.sql.*;
import java.util.Scanner;
class ShowManagement 
{
    int movid;
    int sid;
    String sdate;
    String stime; 
    int stp;
    Scanner sc = new Scanner(System.in);
    MovieManagement mm = new MovieManagement(sc);
    ScreenManagement sm = new ScreenManagement();
    ShowDAO obj = new ShowDAO();

    public void preshow() throws SQLException
    {
        mm.disMov();
        System.out.print("Enter movie id:-");
        movid = sc.nextInt();
        System.out.println();
        sm.ViewScreen();
        System.out.println();

    }

    public void AddShow() throws SQLException
    {
        preshow();
        System.out.println("==========Schedule Movie Show==========");
        System.out.print("Enter Screen_id:-");
        sid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter show date(yyyyy-MM-dd):- ");
        sdate = sc.nextLine();
        System.out.print("Enter show time(HH:MM:SS):-");
        stime = sc.nextLine();
        System.out.print("Enter ticket price:- ");
        stp = sc.nextInt();
        obj.AddShow(movid, sid, sdate, stime, stp);

    }

    public void viewShow() throws SQLException
    {
        mm.disMov();
        System.out.print("Enter movie id:-");
        movid = sc.nextInt();
        System.out.println("==========Available Shows==========");
        obj.viewShow(movid);

    }

    public void SearchShow() throws SQLException
    {
        int choice;
        String scrV;
        System.out.println("==========Search Show==========");
        System.out.println("1.Search by Movie Name");
        System.out.println("2.Search by Theatre Name");
        System.out.println("3.Search by Screen Name");
        System.out.println("4.Search by Show Date");
        System.out.print("Enter your choice:- ");
        choice=sc.nextInt();
        sc.nextLine();

        switch (choice) 
        {
            case 1:
                System.out.print("Enter Movie Name:-");
                scrV = sc.nextLine();
                obj.SearchByMovieName(scrV);                
                break;

            case 2:
                System.out.print("Enter Theatre Name:- ");
                scrV = sc.nextLine();
                obj.SearchByTheatreName(scrV);
                break;

            case 3:
                System.out.print("Enter Screen Name:- ");
                scrV = sc.nextLine();
                obj.SearchByScreenName(scrV);
                break;

            case 4:
                System.out.print("Enter Show Date(yyyy-MM-dd):- ");
                scrV=sc.nextLine();
                obj.SearchByShowDate(scrV);
                break;
        
            default:
                break;
        }
    }

    public void updateShow() throws SQLException
    {
        int choice;
        String scr;
        String scrV;
        viewShow();
        System.out.println();
        System.out.println("==========Update Show Details==========");
        System.out.print("Enter ShowID:-");
        sid=sc.nextInt();
        sc.nextLine();
        System.out.println("1.Update Show Time");
        System.out.println("2.Update Show Date");
        System.out.println("3.Update Ticket Price");
        System.out.print("Enter your choice:- ");
        choice=sc.nextInt();
        sc.nextLine();

        switch (choice) 
        {
            case 1:
                System.out.print("Enter Show Time(HH:MM:SS):- ");
                scrV=sc.nextLine();
                scr="show_time";
                obj.updateShow(scr, scrV, sid);
                
                break;
            
            case 2:
                System.out.print("Enter Show Date(yyyy-MM-dd):- ");
                scrV=sc.nextLine();
                scr="show_date";
                obj.updateShow(scr, scrV, sid);
                break;

            case 3:
                System.out.print("Enter Ticket Price:- ");
                scrV=sc.nextLine();
                scr="ticket_price";
                obj.updateShow(scr, scrV, sid);
                break;
        
            default:
                System.out.println("INVALID CHOICE");
                break;
        }
    }

    public void DelShow() throws SQLException
    {
        viewShow();
        System.out.println();
        System.out.println("==========Delete Show==========");
        System.out.print("Enter ShowID:-");
        sid = sc.nextInt();
        sc.nextLine();
        obj.DelShow(sid);

    }
}
