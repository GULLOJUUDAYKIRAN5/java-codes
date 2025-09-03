import java.sql.*;

public class insert
{
    public static void main(String[] args) throws Exception{
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "SYSTEM", "Uday");
        System.out.println("connected");
        String query="insert into dad1232 values(?,?)";
        PreparedStatement pst=con.prepareStatement(query);
        pst.setString(1,"uday");
        pst.setInt(2,15);
        int i=pst.executeUpdate();
        System.out.print(i+" values are updated");
        con.close();
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        //String query = "INSERT INTO dad1232 (name, age) VALUES (?, ?)";
        
    }
}