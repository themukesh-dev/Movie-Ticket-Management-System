import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.mysql.cj.protocol.ResultsetRow;
class TicketDAO 
{
    public void showthea(int movid) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT th.*
                    FROM theatre th 
                    JOIN(
                    SELECT DISTINCT t.theatre_id
                    FROM screen t
                    JOIN(SELECT m.movie_id,s.screen_id
                    FROM shows s
                    JOIN movie m 
                    ON m.movie_id=s.movie_id
                    WHERE m.movie_id=?) ss
                    ON ss.screen_id=t.screen_id) TT
                    ON th.theatre_id=TT.theatre_id;
                    """;
        
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, movid);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-12s %-25s %-30s %-15s%n",
        "Theatre ID", "Theatre Name", "Location", "City");

        while (rs.next()) 
            {
                System.out.printf("%-12d %-25s %-30s %-15s%n",
                        rs.getInt("theatre_id"),
                        rs.getString("theatre_name"),
                        rs.getString("location"),
                        rs.getString("city"));
            }
    }

    public void disshow(int movid,int theaID) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT s.show_id,
                    t.screen_name,
                    s.show_date,
                    s.show_time,s.ticket_price
                    FROM shows s
                    JOIN screen t
                    ON s.screen_id=t.screen_id
                    WHERE s.movie_id=? AND t.theatre_id=? AND TIMESTAMP(s.show_date, s.show_time) >= NOW()
                    ORDER BY s.show_date, s.show_time;
                    """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, movid);
        ps.setInt(2, theaID);

        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-20s %-15s %-15s %-12s%n",
        "Show ID", "Screen Name", "Show Date", "Show Time", "Price");

        while (rs.next()) 
            {
                LocalDate date = rs.getDate("show_date").toLocalDate();
                System.out.printf("%-10d %-20s %-15s %-15s %-12.2f%n",
                    rs.getInt("show_id"),
                    rs.getString("screen_name"),
                    date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                    rs.getTime("show_time"),
                    rs.getDouble("ticket_price"));
            }

    }

    public void BookTic(int showId,BigDecimal ticketbook,String username,ArrayList<String> selected_seats) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT ticket_price
                    FROM shows
                    WHERE show_id=?;
                    """;
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, showId);

        ResultSet rs = ps.executeQuery();

        BigDecimal ticketprice = null;
        while(rs.next())
        {
            ticketprice=rs.getBigDecimal("ticket_price");
        }

        BigDecimal totalamt = ticketprice.multiply(ticketbook);
       
        System.out.println("Ticket Price: INR " + ticketprice);
        System.out.println("Total Amount: INR " + totalamt);

        String sql1 = "SELECT user_id FROM user WHERE userName=?;";
        PreparedStatement ps1 = con.prepareStatement(sql1);
        ps1.setString(1, username);
        ResultSet rs1 = ps1.executeQuery();
        int user_id=-1;
        if (rs1.next()) 
            {
            user_id = rs1.getInt("user_id");
            } 
            else 
                {
                    System.out.println("User not found");
                }
        
        
        

        String sql2 = "INSERT INTO booking (user_id,show_id,total_amount) VALUES (?,?,?);";
        PreparedStatement ps2 = con.prepareStatement(sql2,Statement.RETURN_GENERATED_KEYS);
        ps2.setInt(1, user_id);
        ps2.setInt(2, showId);
        ps2.setBigDecimal(3, totalamt);
        ps2.executeUpdate();

        ResultSet rs2 = ps2.getGeneratedKeys();
        int bookingid;
        if (rs2.next()) 
        {
            bookingid = rs2.getInt(1);
        } 
        else 
        {
            throw new SQLException("Booking ID generation failed");
        }
       
    
        
        

        String sql3 = """
                    INSERT INTO booking_seat (booking_id, show_seat_id)
                    SELECT ?, ss.show_seat_id
                    FROM show_seat ss
                    JOIN seat s ON ss.seat_id = s.seat_id
                    WHERE ss.show_id = ?
                    AND s.row_name = ?
                    AND s.seat_number = ?
                    AND ss.booking_status = 'Available';
                    """;

        for(String seat:selected_seats)
        {
            String row = seat.substring(0,1);
            int seatNumber = Integer.parseInt(seat.substring(1));
            PreparedStatement ps3 = con.prepareStatement(sql3);
            ps3.setInt(1, bookingid);
            ps3.setInt(2, showId);
            ps3.setString(3, row);
            ps3.setInt(4, seatNumber);
            ps3.executeUpdate();
        }

        System.out.println("Your BookingID:-"+bookingid);
    }

    public void changestat(int showId,ArrayList<String> selected_seats) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql =""" 
                    UPDATE show_seat ss
                    JOIN seat s ON ss.seat_id = s.seat_id
                    SET ss.booking_status = 'Booked'
                    WHERE ss.show_id = ?
                    AND s.row_name = ?
                    AND s.seat_number = ?
                    AND ss.booking_status = 'Available';
                    """;
        
        PreparedStatement ps = con.prepareStatement(sql);

        for(String seat : selected_seats)
        {
            String row = seat.substring(0,1);
            int seatNumber = Integer.parseInt(seat.substring(1));
            ps.setInt(1, showId);
            ps.setString(2, row);
            ps.setInt(3, seatNumber);
            ps.executeUpdate();  
        }
    }

    public void DisplayTic(int BookingID) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT u.userName,b.booking_id,DATE(b.booking_date) AS booking_date
                    FROM user u
                    JOIN booking b
                    ON u.user_id=b.user_id
                    WHERE b.booking_id=?;
                    """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, BookingID);
        
        ResultSet rs = ps.executeQuery();
        

        while(rs.next())
        {
            LocalDate dates = rs.getDate("booking_date").toLocalDate();
            System.out.printf("%-15s: %s%n", "Username", rs.getString("userName"));
            System.out.printf("%-15s: %d%n", "Booking ID", rs.getInt("booking_id"));
            System.out.printf("%-15s: %s%n", "Booking Date", dates.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        }

        String sql1 = """
                    SELECT m.movie_name,dd.theatre_name,dd.location,dd.city,dd.screen_name,dd.show_date,dd.show_time
                    FROM movie m
                    JOIN
                    (
                    SELECT t.theatre_name,t.location,t.city,cc.screen_name,cc.show_date,cc.show_time,cc.movie_id
                    FROM theatre t 
                    JOIN
                    (
                    SELECT s.theatre_id,s.screen_name,bb.show_date,bb.show_time,bb.movie_id
                    FROM screen s
                    JOIN (
                    SELECT sh.show_date,sh.show_time,sh.screen_id,sh.movie_id
                    FROM shows sh
                    JOIN booking b 
                    ON sh.show_id=b.show_id
                    WHERE b.booking_id=?) bb
                    ON s.screen_id=bb.screen_id) cc
                    ON t.theatre_id=cc.theatre_id) dd
                    ON dd.movie_id=m.movie_id;
                    """;
        
        PreparedStatement ps1 = con.prepareStatement(sql1);
        ps1.setInt(1, BookingID);
        ResultSet rs1 = ps1.executeQuery();

        while (rs1.next()) 
            {
                System.out.println();
                System.out.printf("%-15s: %s%n", "Movie", rs1.getString("movie_name"));
                System.out.printf("%-15s: %s%n", "Theatre", rs1.getString("theatre_name"));
                System.out.printf("%-15s: %s%n", "Location", rs1.getString("location"));
                System.out.printf("%-15s: %s%n", "City", rs1.getString("city"));
                System.out.printf("%-15s: %s%n", "Screen", rs1.getString("screen_name"));
                System.out.printf("%-15s: %s%n", "Show Date", rs1.getDate("show_date").toLocalDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
                System.out.printf("%-15s: %s%n", "Show Time", rs1.getTime("show_time"));
            }
            System.out.println();

        String sql2 = """
                    SELECT s.row_name,s.seat_number,cc.total_amount
                    FROM seat s  
                    JOIN
                    (
                    SELECT s.seat_id,bb.total_amount
                    FROM show_seat s
                    JOIN
                    (
                    SELECT b.total_amount,bb.show_seat_id
                    FROM booking b
                    JOIN booking_seat bb
                    ON b.booking_id=bb.booking_id
                    WHERE b.booking_id=?) bb
                    ON s.show_seat_id=bb.show_seat_id) cc
                    WHERE cc.seat_id=s.seat_id;
                    """;
                
        PreparedStatement ps2 = con.prepareStatement(sql2);
        ps2.setInt(1, BookingID);
        ResultSet rs2 = ps2.executeQuery();

        ArrayList<String> seats = new ArrayList<>();
        BigDecimal totalAmount = null;

        while (rs2.next()) 
            {
            String row = rs2.getString("row_name");
            int seatNumber = rs2.getInt("seat_number");

            seats.add(row + seatNumber);
            totalAmount = rs2.getBigDecimal("total_amount");
        }

        System.out.printf("%-15s: %s%n", "Seats", String.join(", ", seats));
        System.out.printf("%-15s: INR %.2f%n", "Total Amount", totalAmount);



    }
    
    public void BookHis(String username) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT ee.booking_id,ee.movie_name,t.theatre_name,ee.show_date,ee.show_time
                    FROM theatre t  
                    JOIN
                    (
                    SELECT ss.theatre_id,dd.booking_id,dd.movie_name,dd.show_date,dd.show_time
                    FROM screen ss
                    JOIN
                    (
                    SELECT 	cc.booking_id,m.movie_name,cc.show_date,cc.show_time,cc.screen_id
                    FROM movie m
                    JOIN
                    (
                    SELECT bb.booking_id,s.movie_id,s.screen_id,s.show_date,s.show_time
                    FROM shows s 
                    JOIN
                    (
                    SELECT b.booking_id,b.show_id
                    FROM booking b
                    JOIN(
                    SELECT user_id FROM user
                    WHERE userName=?) aa
                    ON aa.user_id=b.user_id) bb
                    ON bb.show_id = s.show_id) cc
                    ON cc.movie_id=m.movie_id) dd
                    ON ss.screen_id=dd.screen_id) ee
                    ON ee.theatre_id = t.theatre_id;
                    """;
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-12s %-20s %-20s %-15s %-12s%n",
        "Booking ID", "Movie", "Theatre", "Show Date", "Show Time");

        System.out.println("----------------------------------------------------------------------------");

        while (rs.next())
            {
                System.out.printf("%-12d %-20s %-20s %-15s %-12s%n",
                rs.getInt("booking_id"),
                rs.getString("movie_name"),
                rs.getString("theatre_name"),
                rs.getDate("show_date").toLocalDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                rs.getTime("show_time"));
            }
        


    }
}
