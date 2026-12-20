import java.sql.*;
public class UserDAO 
{
   
    
    public void UserRegis(String name, int age, String gender, String no) throws SQLException
    {
        Connection con = DbConnection.getConnection();
        String regis = "INSERT INTO user(name,age,gender,phone_no) VALUES(?,?,?,?);";
        PreparedStatement ps = con.prepareStatement(regis,Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, gender);
        ps.setString(4, no);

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
    
}
