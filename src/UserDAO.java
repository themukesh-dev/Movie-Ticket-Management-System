import java.sql.*;
public class UserDAO 
{
   
    
    public void UserRegis(String name, String age, String gender, String no,String pass) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String regis = "INSERT INTO user(name,age,gender,phone_no,passWord) VALUES(?,?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(regis,Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setString(2, age);
        ps.setString(3, gender);
        ps.setString(4, no);
        ps.setString(5,pass);

        ps.executeUpdate();
        

        ResultSet rs = ps.getGeneratedKeys();
        
        int user_id=0;
        if(rs.next())
        {
             user_id=rs.getInt(1);
        }

        String username = "UPDATE user SET userName=CONCAT(SUBSTRING_INDEX(name,' ',1),user_id) WHERE user_id=?;";
        PreparedStatement us = con.prepareStatement(username);
        us.setInt(1, user_id);
        us.executeUpdate();

        String getUsername = "SELECT userName FROM user WHERE user_id=?;";
        PreparedStatement gs = con.prepareStatement(getUsername);
        gs.setInt(1, user_id);
        ResultSet rs1 = gs.executeQuery();
        
        if(rs1.next())
        {
            System.out.println("Your Username----->  "+ rs1.getString("userName"));
        }

        System.out.println("==========User Registered Successfully==========");
    }

    public void ViewUser(String userName) throws SQLException
    {
        Connection con = DbConnection.getConnection(); 
        String sql="SELECT name,age,gender,phone_no FROM user WHERE userName=?;";
        PreparedStatement vu = con.prepareStatement(sql);
        vu.setString(1, userName);
        ResultSet rs = vu.executeQuery();

        if(rs.next())
        {
            System.out.println("Name:- "+rs.getString("name"));
            System.out.println("Age:- "+rs.getString("age"));
            System.out.println("Gender:- "+rs.getString("gender"));
            System.out.println("Contact number:- "+rs.getString("phone_no"));
        }
        else
        {
            System.out.println("INVALID USERNAME");
        }
    }

    public boolean Login(String userName,String pass) throws SQLException
    {
        Connection con = DbConnection.getConnection(); 
        String sql = "SELECT userName FROM user WHERE userName=? AND passWord=?;";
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

    public void UpdateUser(String WUpdate,String update,String userName) throws SQLException
    {
        Connection con = DbConnection.getConnection(); 
        String sql = "UPDATE user SET "+WUpdate+" = ? WHERE userName=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, update);
        ps.setString(2, userName);
        int row=ps.executeUpdate();

        if(row>0)
        {
            System.out.println("==========User Details Updated Successfully========");
        }
        else
        System.out.println("Update Failed");    
    }

    public void DeleteUser(String usernName) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String sql = "DELETE FROM user WHERE userName=?;";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, usernName);
        int row=ps.executeUpdate();

        if(row>0)
        {
            System.out.println("==========User Deleted Successfully==========");
        }
        else
            System.out.println("Delete Failed");

    }
    
}
