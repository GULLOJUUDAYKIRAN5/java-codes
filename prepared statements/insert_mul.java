import java.sql.*;
import  java.util.Scanner;
public class insert_mul
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        System.out.println("connected");
        String query="insert into dad1232 (name,age) values(?,?)";
        PreparedStatement pst=con.prepareStatement(query);
        Scanner sc=new Scanner(System.in);
        int rows=0;
        while(true) {
            System.out.println("enter the name");
            String name=sc.next();
            pst.setString(1,name);
            System.out.println("enter the age");
            int age=sc.nextInt();
            pst.setInt(2,age);
            int i=pst.executeUpdate();
            rows+=i;
            System.err.println("enter 1 to enter new row 0 to stop");
            int a=sc.nextInt();
            if(a!=1)
            {
            break;
            }
            System.err.println(rows+" are updated");
        }
        
        con.close();
        }
        catch(Exception e)
        {
            System.err.println("not connected");
        }

    }
}