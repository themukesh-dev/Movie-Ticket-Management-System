import java.sql.*;
import java.time.LocalDate;

class MovieDAO 
{
    public boolean LoginAdmin(String userName,String pass) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT userName FROM admin WHERE userName=? AND passWord=?;";
        PreparedStatement log = con.prepareStatement(sql);
        log.setString(1, userName);
        log.setString(2, pass);
        ResultSet rs = log.executeQuery();

        if(rs.next())
        {
            System.out.println("Login Successful");
            System.out.println("Logged in as "+rs.getString("userName"));
            return true;
        }
        else
        {
            System.out.println("INVALID CREDENTIALS");
            return false;
        }
    }
    
    public void addMovie(String movie,String dir,String genre,String lang,LocalDate releDate ) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "INSERT INTO movie(movie_name,director_name,genre,language,release_date) VALUES(?,?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, movie);
        ps.setString(2, dir);
        ps.setString(3, genre);
        ps.setString(4, lang);
        ps.setObject(5, releDate);

        int r = ps.executeUpdate();

        if(r>0)
        {
            System.out.println("Movie added successfully!");
        }
        else
            System.out.println("Failed to add movie");
        
    }

    public void disMov() throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT * FROM movie;";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-5s %-20s %-20s %-15s %-15s%n",
        "ID", "Movie Name", "Director", "Language","Genre");
        System.out.println("----------------------------------------------------------------------------");
        while(rs.next())
        {
            System.out.printf("%-5d %-20s %-20s %-15s %-15s%n",
            rs.getInt("movie_id"),
            rs.getString("movie_name"),
            rs.getString("director_name"),
            rs.getString("language"),
            rs.getString("genre"));
        }
    }

    public void updateMovie(String WUpdate,String Update,int id) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "UPDATE movie SET "+WUpdate+" = ? WHERE movie_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, Update);
        ps.setInt(2, id);
        int row = ps.executeUpdate();
        if(row>0)
        {
            System.out.println("Update Successful!!");
        }
        else
            System.out.println("Update Failed");

    }

    public void Search(String movie) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql="SELECT * FROM movie WHERE movie_name=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, movie);
        ResultSet rs = ps.executeQuery();

        System.out.printf("%-5s %-20s %-20s %-15s %-15s %-10s%n",
        "ID", "Movie Name", "Director", "Language","Genre","Release Date");
        System.out.println("--------------------------------------------------------------------------------------------");
        if(rs.next())
        {
            System.out.printf("%-5d %-20s %-20s %-15s %-15s %-10s%n",
            rs.getInt("movie_id"),
            rs.getString("movie_name"),
            rs.getString("director_name"),
            rs.getString("language"),
            rs.getString("genre"),
            rs.getString("release_date"));

        }
        else
            System.out.println("Movie not found");

    } 

    public void DeleteMov(int id) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "DELETE FROM movie WHERE movie_id=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        int row = ps.executeUpdate();
        if(row>0)
        {
            System.out.println("Delete Successful!!");
        }
        else
            System.out.println("Deletion Failed");

    }

}
