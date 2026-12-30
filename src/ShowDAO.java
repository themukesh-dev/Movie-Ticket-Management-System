import java.sql.*;


public class ShowDAO
{
    public void AddShow(int movid,int sid,String sdate,String stime,int stp) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO shows (movie_id,screen_id,show_date,show_time,ticket_price) VALUES(?,?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1, movid);
        ps.setInt(2, sid);
        ps.setString(3, sdate);
        ps.setString(4, stime);
        ps.setInt(5, stp);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Show added successfully!");
        }
        else
            System.out.println("Failed to add show");

        ResultSet rs = ps.getGeneratedKeys();

        int show_id=0;
        if(rs.next())
        {
            show_id=rs.getInt(1);
        }

        

        String sql1="""
        INSERT INTO show_seat(show_id,seat_id)
        SELECT ?,seat_id
        FROM seat
        WHERE screen_id=?;
        """;
        PreparedStatement ps1 = con.prepareStatement(sql1);
        ps1.setInt(1, show_id);
        ps1.setInt(2, sid);
        ps1.executeUpdate();

    }

    public void viewShow(int movid) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM shows WHERE movie_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, movid);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-12s %-12s %-15s %-15s %-12s%n",
        "Show ID", "Movie ID", "Screen ID", "Show Date", "Show Time", "Ticket Price");

        System.out.println("--------------------------------------------------------------------------------");

        while (rs.next()) 
            {
            System.out.printf("%-10d %-12d %-12d %-15s %-15s %-12s%n",
                    rs.getInt("show_id"),
                    rs.getInt("movie_id"),
                    rs.getInt("screen_id"),
                    rs.getDate("show_date"),
                    rs.getTime("show_time"),
                    rs.getBigDecimal("ticket_price"));
            }
        
    }

    public void SearchByMovieName(String srv) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT s.* , m.movie_name
                    FROM shows s
                    JOIN movie m
                    ON s.movie_id = m.movie_id
                    WHERE m.movie_name=?;
                    """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, srv);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-25s %-12s %-12s %-15s %-12s%n",
        "Show ID", "Movie Name", "Movie ID", "Screen ID", "Show Date", "Show Time");

        System.out.println("--------------------------------------------------------------------------------");

        while (rs.next()) 
            {
        System.out.printf("%-10d %-25s %-12d %-12d %-15s %-12s%n",
            rs.getInt("show_id"),
            rs.getString("movie_name"),
            rs.getInt("movie_id"),
            rs.getInt("screen_id"),
            rs.getDate("show_date"),
            rs.getTime("show_time"));
            }
    }

    public void SearchByTheatreName(String srcV) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT s.*,g.theatre_name
                    FROM shows s 
                    JOIN (
                    SELECT sn.screen_id,t.theatre_name
                    FROM theatre t
                    JOIN screen sn
                    ON t.theatre_id=sn.theatre_id
                    WHERE t.theatre_name=?
                    ) g
                    ON s.screen_id=g.screen_id;
                    """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, srcV);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-12s %-12s %-15s %-12s %-25s%n",
        "Show ID", "Movie ID", "Screen ID", "Show Date", "Show Time", "Theatre Name");

        System.out.println("----------------------------------------------------------------------------------------");

        while (rs.next()) 
            {
            System.out.printf("%-10d %-12d %-12d %-15s %-12s %-25s%n",
                    rs.getInt("show_id"),
                    rs.getInt("movie_id"),
                    rs.getInt("screen_id"),
                    rs.getDate("show_date"),
                    rs.getTime("show_time"),
                    rs.getString("theatre_name"));
            }
    }

    public void SearchByScreenName(String scrV) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT s.*,sn.screen_name
                    FROM shows s
                    JOIN  screen sn
                    ON s.screen_id=sn.screen_id
                    WHERE sn.screen_name=?;
                    """;  
                    
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1,scrV);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-12s %-12s %-15s %-12s %-15s%n",
        "Show ID", "Movie ID", "Screen ID", "Show Date", "Show Time", "Screen Name");

        System.out.println("--------------------------------------------------------------------------------");

        while (rs.next()) 
            {
            System.out.printf("%-10d %-12d %-12d %-15s %-12s %-15s%n",
                    rs.getInt("show_id"),
                    rs.getInt("movie_id"),
                    rs.getInt("screen_id"),
                    rs.getDate("show_date"),
                    rs.getTime("show_time"),
                    rs.getString("screen_name"));
            }
    }

    public void SearchByShowDate(String scrV) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT * FROM shows
                    WHERE show_date=?;
                    """;
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, scrV);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-12s %-12s %-15s %-15s %-12s%n",
        "Show ID", "Movie ID", "Screen ID", "Show Date", "Show Time", "Ticket Price");

        System.out.println("--------------------------------------------------------------------------------");

        while (rs.next()) 
            {
            System.out.printf("%-10d %-12d %-12d %-15s %-15s %-12s%n",
                    rs.getInt("show_id"),
                    rs.getInt("movie_id"),
                    rs.getInt("screen_id"),
                    rs.getDate("show_date"),
                    rs.getTime("show_time"),
                    rs.getBigDecimal("ticket_price"));
            }
    }

    public void updateShow(String scr,String scrV,int sid) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "Update shows SET "+scr+"=? WHERE show_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, scrV);
        ps.setInt(2, sid);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Show updated successfully!");
        }
        else
            System.out.println("Failed to update show");

    }

    public void DelShow(int sid) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "DELETE FROM shows WHERE show_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, sid);
        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Show deleted successfully!");
        }
        else
            System.out.println("Failed to delete show");
    }
    
    public void showOnId(int sid) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = """
                    SELECT s.show_id,m.movie_name,s.screen_id,s.show_date,s.show_time,s.ticket_price
                    FROM shows s
                    JOIN movie m
                    ON s.movie_id=m.movie_id
                    WHERE s.screen_id=?;
                    """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, sid);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-10s %-20s %-12s %-15s %-15s %-12s%n",
        "Show ID", "Movie Name", "Screen ID", "Show Date", "Show Time", "Ticket Price");

        System.out.println("------------------------------------------------------------------------------------------");

        while (rs.next()) 
            {
                System.out.printf("%-10d %-20s %-12d %-15s %-15s %-12s%n",
                    rs.getInt("show_id"),
                    rs.getString("movie_name"),
                    rs.getInt("screen_id"),
                    rs.getDate("show_date"),
                    rs.getTime("show_time"),
                    rs.getBigDecimal("ticket_price"));
            }

    }

    public void setSeat() throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql1="""
        INSERT INTO show_seat(show_id,seat_id)
        SELECT ?,seat_id
        FROM seat
        WHERE screen_id=?;
        """;
        PreparedStatement ps = con.prepareStatement(sql1);


    }
}


