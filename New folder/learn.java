import java.sql.*;

public class learn {
    public static void main(String[] args) throws Exception {
        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.OracleDriver");

            // Establish the connection to the database
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "SYSTEM", "Uday");

            // Prepare the callable statement for the stored procedure call
            CallableStatement cst = con.prepareCall("{call demo(?,?,?)}");

            // Set input parameter
            cst.setInt(1, 11);

            // Register the output parameters
            cst.registerOutParameter(2, java.sql.Types.VARCHAR); // for bname
            cst.registerOutParameter(3, java.sql.Types.VARCHAR); // for color

            // Execute the stored procedure
            cst.execute();

            // Retrieve the output parameters
            String bname = cst.getString(2);
            String color = cst.getString(3);

            // Print the result
            System.out.println(bname + " " + color);

            // Close the connection
            con.close();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
