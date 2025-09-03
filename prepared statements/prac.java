import java.sql.*;
public class prac
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        System.out.println("connected");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        String query="select * from boat1238";
        PreparedStatement pst=con.prepareStatement(query);
        ResultSet rs=pst.executeQuery();
        ResultSetMetaData rsmt=rs.getMetaData();
        int a=rsmt.getColumnCount();
        System.out.println("the noof columns are "+a+" the column name is "+rsmt.getColumnName(2));
        System.out.println("the column type is "+a+" "+rsmt.getColumnTypeName(2));
        System.out.println("the size of first column is "+rsmt.getPrecision(1));

        con.close();
        }
        catch(Exception e)
        {
            System.out.println("error while connecting");
        }

    }
}