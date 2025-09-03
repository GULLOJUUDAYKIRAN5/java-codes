import java.sql.*;
public class ques1
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        System.out.println("connected");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        DatabaseMetaData dbmd=con.getMetaData();
        System.out.println("the user is "+dbmd.getUserName());
        System.out.println("the driver name is "+dbmd.getDriverName());
        System.out.println("the driver version is "+dbmd.getDriverVersion());
        System.out.println("the driver product name is  "+dbmd.getDatabaseProductName());
        System.out.println("the product version is "+dbmd.getDatabaseProductVersion());
        con.close();
        }
        catch(Exception e)
        {
            System.out.println("error while connecting");
        }

    }
}