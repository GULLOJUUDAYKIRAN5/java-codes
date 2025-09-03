import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertingData {
    public static void main(String[] args) throws Exception {
        // Load the Oracle JDBC driver
        Class.forName("oracle.jdbc.OracleDriver");
        
        // Establish connection
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "SYSTEM", "Uday");
        
        // Prepare SQL query with placeholders
        String query = "INSERT INTO dad1232 (name, age) VALUES (?, ?)";
        PreparedStatement pstmt = con.prepareStatement(query);
          
        Scanner sc = new Scanner(System.in);
        int rowCount = 0;
        
        while (true) {
            // Input: name first, then age
            System.out.println("Enter the name:");
            String name = sc.next();
            
            System.out.println("Enter the age:");
            int age = sc.nextInt();
            
            // Set values in the prepared statement
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            
            // Execute the update
            int rowsAffected = pstmt.executeUpdate();
            rowCount += rowsAffected;
            
            // Ask if user wants to insert more data
            System.out.println("Enter 1 if you want to insert more values, else enter 0:");
            int choice = sc.nextInt();
            if (choice != 1) {
                break;
            }
        }
        
        // Output the number of rows updated
        System.out.println(rowCount + " rows were updated.");
        
        // Close resources
        pstmt.close();
        con.close();
        sc.close();
    }
}