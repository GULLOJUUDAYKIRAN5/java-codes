import java.sql.*;
public class retrive
{
    public static void main(String[] args) throws  Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        System.out.println("connected");
        String query="select * from dad1232";
        PreparedStatement pst=con.prepareStatement(query);
        ResultSet rs=pst.executeQuery();
        while(rs.next())
        {
            System.out.println(rs.getString(1)+" "+rs.getInt(2));
        }
       con.close();
        }
        catch(Exception e)
        {
              System.out.println("connection fail");
        }

    }
}