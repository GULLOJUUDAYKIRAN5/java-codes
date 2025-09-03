import java.sql.*;
public class prepared
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        String y="update dad1232 set name='kiran' where age=5";
        PreparedStatement psts=con.prepareStatement(y);
        int i=psts.executeUpdate();
        String x="select * from dad1232";
        PreparedStatement pst=con.prepareStatement(x);
        ResultSet rs=pst.executeQuery();
        while(rs.next())
        {
            System.out.println(rs.getString(1)+" "+rs.getInt(2));
        } 
        con.close();
        pst.close();
        psts.close();
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            
        }
    }
}
