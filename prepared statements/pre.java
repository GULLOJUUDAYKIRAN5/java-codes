import java.sql.*;
public class pre{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        Statement st=con.createStatement();
        String query="select * from dad1232";
        ResultSet rs=st.executeQuery(query);
        while(rs.next())
        {
           System.out.println(rs.getString(1) +" "+ rs.getInt(2));
        }
       con.close();
       st.close();
        }
        catch(Exception e)
        {
            System.out.println("eroor connecting");
        }

    }
}