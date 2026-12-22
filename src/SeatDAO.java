import java.sql.*;
class SeatDAO 
{
    public void seatlay(int sid,int scap) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO seat(screen_id,row_name,seat_number) VALUES(?,?,?);";
        PreparedStatement ps = con.prepareStatement(sql);
        int srow = 10;
        for(int i=0;i<scap;i++)
        {
            char row = (char)('A'+(i/srow));
            int seatNumber = (i % srow) + 1; 
            ps.setInt(1, sid);
            ps.setString(2, String.valueOf(row));
            ps.setInt(3, seatNumber);
            ps.addBatch();


        }
        ps.executeBatch();

        System.out.println("Seat layout created successfully!");

    }

    public void AvailSeat(int ShowID) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT s.row_name, s.seat_number, ss.booking_status
                    FROM seat s
                    JOIN show_seat ss
                    ON s.seat_id = ss.seat_id
                    WHERE ss.show_id = ?
                    ORDER BY s.row_name, s.seat_number;
                    """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, ShowID);

        ResultSet rs = ps.executeQuery();

        String currentRow = "";
        while (rs.next()) {

        String row = rs.getString("row_name");
        int seatNumber = rs.getInt("seat_number");
        String status = rs.getString("booking_status");

        if (!currentRow.equals(row)) {
            System.out.println();
            System.out.print(row + "  ");
            currentRow = row;
        }

        if (status.equals("Booked")) {
            System.out.printf("%-5s", "X");
        } else {
            System.out.printf("%-5s", row + seatNumber);
        }
    }

        System.out.println();
        System.out.println();
        System.out.println("X = Booked");

        rs.close();
        ps.close();
    }

    public void viewLay(int sid) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT row_name,seat_number FROM seat WHERE screen_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, sid);
        ResultSet rs = ps.executeQuery();

        char currentRow = ' ';

        while (rs.next()) 
            {

            String row = rs.getString("row_name");
            int seatNumber = rs.getInt("seat_number");

            if (currentRow != row.charAt(0)) 
                {
                System.out.println();
                System.out.print(row + "  ");
                currentRow = row.charAt(0);
                }

            System.out.printf("%-5s", row + seatNumber);
            }

        System.out.println();
        rs.close();
        ps.close();


    }
}
