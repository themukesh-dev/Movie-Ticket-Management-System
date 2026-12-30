import java.util.ArrayList;
import java.util.Scanner;
import java.math.BigDecimal;
import java.sql.*;

class TicketBooking 
{
    Scanner sc = new Scanner(System.in);
    MovieManagement mm = new MovieManagement(sc);
    TicketDAO td = new TicketDAO();
    SeatDAO SD = new SeatDAO();
    int movid;
    int theaID;
    int showid;
    int bookingid;
    String username;
    BigDecimal ticketbook;
    

    public void ticketbook() throws SQLException
    {
        System.out.print("Enter UserName:-");
        username = sc.next();
        System.out.println();
        mm.disMov();
        System.out.println();
        System.out.print("Enter movie id:-");
        movid = sc.nextInt();
        System.out.println();
        System.out.println("==========Select Available Theatres==========");
        td.showthea(movid);
        System.out.println();
        System.out.print("Enter TheatreID:-"); 
        theaID = sc.nextInt();
        System.out.println();
        System.out.println("==========Select Available Shows==========");
        td.disshow(movid, theaID);
        System.out.println();
        System.out.print("Enter ShowID:-");
        showid = sc.nextInt();
        System.out.println();
        System.out.println("==========Select Available Seats==========");
        SD.AvailSeat(showid);
        System.out.println();
        System.out.print("Enter number of tickets to book:-");
        ticketbook = sc.nextBigDecimal();
        System.out.println();
        ArrayList<String> selected_seats = new ArrayList();
        for(int i=0;i < ticketbook.intValue();i++)
        {
            String seatnum;
            System.out.print("Enter seat number:-");
            seatnum = sc.next();
            selected_seats.add(seatnum);
        }
        System.out.println();
        System.out.print("Selected seats:-");
            for(String seat : selected_seats)
            {
                System.out.print(seat+ " ");
            }
        System.out.println();
        System.out.print("Confirm(Y,N):-");
        String c = sc.next();
        switch (c.toUpperCase()) 
        {
            case "Y":
                td.BookTic(showid, ticketbook, username, selected_seats);
                td.changestat(showid, selected_seats);
                System.out.println("Ticket Booking Successful!!");
                break;
            
            case "N":
                System.out.println("Try Again Later");
                break;

            default:
                System.out.println("INVALID CHOICE");
                break;
        }
    }

    public void DisplayTic() throws SQLException
    {
        System.out.print("Enter your BookingID:-");
        bookingid = sc.nextInt();
        System.out.println();
        System.out.println("==========Ticket Details==========");
        System.out.println();
        td.DisplayTic(bookingid);

    }

    public void BookHis() throws SQLException
    {
        System.out.print("Enter your username:- ");
        username = sc.next();
        System.out.println();
        System.out.println("==========Booking History==========");
        System.out.println();
        td.BookHis(username);
    }

    
}
