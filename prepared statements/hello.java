import java.sql.*;
public class hello
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        System.out.println("connected");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        String query="select * from boat1238";
        PreparedStatement pst=con.prepareStatement(query);
        ResultSet rs=pst.executeQuery();
        while(rs.next())
        {
            System.out.println(rs.getString(2)+" "+rs.getString(3));
        }
        ResultSetMetaData rsmt=rs.getMetaData();
        int a=rsmt.getColumnCount();
        System.out.println("the noof columns are "+a+" "+rsmt.getColumnName(2));
        con.close();
        }
        catch(Exception e)
        {
            System.out.println("error while connecting");
        }

    }
}