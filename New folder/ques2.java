import java.sql.*;

public class ques2 {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "SYSTEM", "Uday");

            // Prepare the callable statement for the stored procedure
            CallableStatement cst = con.prepareCall("{call update_student_grade(?)}");
            
            // Assume the current grade is 45
            cst.setInt(1, 45);  // Setting IN parameter (grade)
            
            // Register the OUT parameter (updated grade)
            cst.registerOutParameter(1, java.sql.Types.INTEGER);
            
            // Execute the stored procedure
            cst.execute();
            
            // Get the updated grade
            int updatedGrade = cst.getInt(1);
            System.out.println("Updated grade: " + updatedGrade);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
