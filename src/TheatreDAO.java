import java.sql.*;
class TheatreDAO 
{
    public void AddThea(String TheatreName,String loc,String city) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO theatre(theatre_name,location,city) VALUES (?,?,?);";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, TheatreName);
        ps.setString(2, loc);
        ps.setString(3, city);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Theatre added successfully!");
        }
        else
            System.out.println("Failed to add theatre");
    }

    public void SearchThea(String scr,String scrV) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM theatre WHERE "+scr+"=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, scrV);
        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
        System.out.printf("%-10s %-25s %-35s %-15s%n",
        "ID", "Theatre Name", "Location", "City");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-10d %-25s %-35s %-15s%n",
            rs.getInt("theatre_id"),
            rs.getString("theatre_name"),
            rs.getString("location"),
            rs.getString("city"));
        }
        else
            System.out.println("No Theatre Found");
    }

    public void ViewThea() throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM theatre;";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.printf("%-10s %-25s %-35s %-15s%n",
        "ID", "Theatre Name", "Location", "City");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-10d %-25s %-35s %-15s%n",
            rs.getInt("theatre_id"),
            rs.getString("theatre_name"),
            rs.getString("location"),
            rs.getString("city"));
        }    
    }

    public void DelThea(String TheatreName) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "DELETE FROM theatre WHERE theatre_name=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, TheatreName);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Theatre deleted successfully!");
        }
        else
            System.out.println("Failed to delete theatre");

    }

    public void UpdateTheatre(String scr,String scrV,String TheatreName) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql="UPDATE theatre SET "+scr+" =? WHERE theatre_name=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, scrV);
        ps.setString(2, TheatreName);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Theatre updated successfully!");
        }
        else
            System.out.println("Failed to update theatre");

    }

    public void onlythea() throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM theatre;";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while(rs.next())
        {
           System.out.printf("%-10s %-25s%n",
        "ID", "Theatre Name");
        System.out.println("-----------------------------");
        System.out.printf("%-10d %-25s%n",
            rs.getInt("theatre_id"),
            rs.getString("theatre_name"));
        }
    }





    

    
}
