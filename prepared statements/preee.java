import java.sql.*;
public class preee{
    public static void main(String[] args) throws  Exception{
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        String x="insert into dad1232 values(?,?)";
        PreparedStatement pst=con.prepareStatement(x);
        pst.setString(1,"mahesh");
        pst.setInt(2,5);
        int i=pst.executeUpdate();
        System.out.println(i+"rows are updated");
        con.close();
        pst.close();
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}