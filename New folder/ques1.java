import java.sql.*;

public class ques1 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver"); // Load the Oracle JDBC driver
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "SYSTEM", "Uday"); // Connect to the DB
            
            CallableStatement cst = con.prepareCall("{call getstudentdetails(?, ?)}"); // Call the stored procedure
            
            cst.setInt(1, 1); // Input parameter (sid)
            cst.registerOutParameter(2, java.sql.Types.VARCHAR); // Register the output parameter (sbranch)
            
            cst.execute(); // Execute the procedure
            
            String branch = cst.getString(2); // Get the output value
            System.out.println("The branch is: " + branch); // Print the result
            
        } catch (Exception e) {
            e.printStackTrace(); // Handle exceptions
        }
    }
}
