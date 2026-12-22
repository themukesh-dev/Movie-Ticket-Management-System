import java.sql.*;
class ScreenDAO
{
    public void AddScreen(int id,int snum,String sname,int scap) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO screen(theatre_id,screen_number,screen_name,total_seats) VALUES(?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setInt(2, snum);
        ps.setString(3, sname);
        ps.setInt(4, scap);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Screen added successfully!");
        }
        else
            System.out.println("Failed to add screen");
    }

    public void ViewScreen(int id) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM screen WHERE theatre_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        System.out.printf("%-10s %-12s %-20s %-15s %-15s%n",
        "Screen ID", "Theatre ID", "Screen Name", "Screen Number", "Total Seats");

        System.out.println("------------------------------------------------------------------------");

        while (rs.next()) 
            {
        System.out.printf("%-10d %-12d %-20s %-15d %-15d%n",
            rs.getInt("screen_id"),
            rs.getInt("theatre_id"),
            rs.getString("screen_name"),
            rs.getInt("screen_number"),
            rs.getInt("total_seats"));
            }
    }

    public void UpdateScreen(int id,String scr,String scrV) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "UPDATE screen SET "+scr+"=? WHERE theatre_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, scrV);
        ps.setInt(2, id);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Screen updated successfully!");
        }
        else
            System.out.println("Failed to update screen");
    }

    public void DelScr(int id,int snum) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "DELETE FROM screen WHERE theatre_id=? AND screen_number=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setInt(2, snum);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Screen deleted successfully!");
        }
        else
            System.out.println("Failed to delete screen");
    }

    public void onlyScr(int id) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM screen WHERE theatre_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        System.out.printf("%-10s %-20s %-15s%n",
        "Screen ID", "Screen Name","Total Seats");

        System.out.println("-------------------------------------------------");

        while (rs.next()) 
            {
        System.out.printf("%-10d %-20s %-15s%n ",
            rs.getInt("screen_id"),
            rs.getString("screen_name"),
            rs.getString("total_seats")
            );
            }
    }
}
