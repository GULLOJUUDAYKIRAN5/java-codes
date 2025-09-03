import java.sql.*;
public class demo
{
    public static void main(String[] args) throws Exception{
        {   
            try{
            Class.forName("oracle.jdbc.OracleDriver");
            System.out.println("connected");
            Connection con=DriverManager.getConnection("z","SYSTEM","Uday");
            String query="update dad1232 set name='naveen' where age=15";
            PreparedStatement pst=con.prepareStatement(query);
            int i=pst.executeUpdate();
            System.out.println(i +" rows are updated");
            con.close();
             }
             catch(Exception e)
             {
                System.out.print(e.getMessage());
             }
        }
    }
}