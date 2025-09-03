import java.sql.*;
import java.util.Scanner;
public class book
{
    public static void main(String[] args) throws Exception {
        try{
            Class.forName("oracle.jdbc.OracleDriver");
            System.out.println("connected");
            Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
            String x="insert into boat1238(bid,bname,color) values(?,?,?)";
            Scanner sc=new Scanner(System.in);
            PreparedStatement pst=con.prepareStatement(x);
            System.out.println("enter the bid bname and color");
            int a=sc.nextInt();
            pst.setInt(1,a);
            String b=sc.next();
            pst.setString(2, b);
            String c=sc.next();
            pst.setString(3, c);
            int i= pst.executeUpdate();
           System.err.println(i+" rows are upadted");
           ResultSet rs=pst.executeQuery("select * from boat1238");
           ResultSetMetaData rsmt=rs.getMetaData();
           System.out.println(rsmt.getColumnCount()+" "+rsmt.getColumnName(2)+" "+rsmt.getColumnTypeName(3));
           con.close();
        }
        catch(Exception e)
        {
            System.err.println("there was an error");
        }
    }
}