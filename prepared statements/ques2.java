import java.sql.*;
public class ques2
{
    public static void main(String[] args)throws  Exception {
        try{
            Class.forName("oracle.jdbc.OracleDriver");
            System.out.println("connected");
            Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
            String b="select * from emp1238";
            PreparedStatement pst=con.prepareStatement(b);
            ResultSet rs=pst.executeQuery();
            ResultSetMetaData rst=rs.getMetaData();
            System.out.println("the noof columns are "+rst.getColumnCount());
            for(int i=1;i<=rst.getColumnCount();i++)
            {
                System.out.println("the column "+i+"name is "+rst.getColumnName(i));
            }
            }
            catch(Exception e)
            {
                System.out.println("not connected");
            }
}
}