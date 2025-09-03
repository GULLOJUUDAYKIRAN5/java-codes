import java.sql.*;
public class ques3
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        System.out.println("connected");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        String query="select * from stud1238";
        PreparedStatement pst=con.prepareStatement(query);
        ResultSet rs=pst.executeQuery();
        ResultSetMetaData rsmt=rs.getMetaData();
        System.out.println("the column count is"+rsmt.getColumnCount());
        for(int i=1;i<=rsmt.getColumnCount();i++)
        {
            System.out.println("the column "+i+"  details");
            System.out.println("COLUMN NAME IS "+rsmt.getColumnName(i)+" the column type name is "+rsmt.getColumnTypeName(i));
        }
        con.close();
        }
        catch(Exception e)
        {
            System.out.println("error while connecting");
        }

    }
}