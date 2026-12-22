import java.sql.*;
import java.util.Scanner;

class SeatManagement 
{
    int tid;
    int sid;
    int scap;
    int showId;
    String c;
    TheatreDAO td = new TheatreDAO();
    ScreenDAO sd = new ScreenDAO();
    ShowDAO sdd = new ShowDAO();
    SeatDAO SD = new SeatDAO();
    
    Scanner sc = new Scanner(System.in);

    public void preseat() throws SQLException
    {
        System.out.println("==========Available Theatres==========");
        System.out.println();
        td.onlythea();
        System.out.println();
        System.out.print("Enter TheatreID:-");
        tid = sc.nextInt();
        sc.nextLine();
        System.out.println();
        System.out.println("==========Available Screens==========");
        System.out.println();
        sd.onlyScr(tid);
        System.out.println();
        System.out.print("Enter ScreenID:-");
        sid = sc.nextInt();
        sc.nextLine();
    }

    public void seatlay() throws SQLException
    {
        preseat();
        System.out.print("Enter seat capacity:-");
        scap = sc.nextInt();
        sc.nextLine();

        int srow=10;
        for(int i=0;i<scap;i++)
        {
            char row = (char) ('A' + (i / srow));
            int seatNumber = (i % srow) + 1;
            System.out.print(row + "" + seatNumber + " ");

            if ((i + 1) % srow == 0) 
                {
            System.out.println();
                }
        }
        System.out.print("Confirm(Y,N):-");
        c = sc.next();
        switch (c) 
        {
            case "Y":
                SD.seatlay(sid,scap);
                break;
        
            default:
                System.out.println("Layout Rejected");
                break;
        }
    } 
    
    public void viewAval() throws SQLException
    {
        preseat();
        System.out.println();
        sdd.showOnId(sid);
        System.out.println();
        System.out.print("Enter ShowID:-");
        showId = sc.nextInt();
        sc.nextLine();
        System.out.println();
        System.out.println("==========Booking Status==========");
        SD.AvailSeat(showId);
    }

    public void viewlay() throws SQLException
    {
        preseat();
        System.out.println();
        System.out.println("==========Seat Layout==========");
        SD.viewLay(sid);
    }


    



        




}

