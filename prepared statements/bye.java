import java.sql.*;
public  class bye
{
    public static void main(String[] args) throws Exception {
        try{
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","Uday");
        String x="insert into dad1232 values('deeepak',5)";
        Statement st=con.createStatement();
        int i=st.executeUpdate(x);
        String y="select * from dad1232";
        ResultSet rs= st.executeQuery(y);
        while(rs.next())
        {
            System.out.println(rs.getString(1)+" "+rs.getInt(2));
        }
        con.close();
        st.close();
        }
        catch(Exception e)
        {
            System.out.println("hello");
        }
    }
}