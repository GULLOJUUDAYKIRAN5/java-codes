CREATE OR REPLACE PROCEDURE update_student_grade (p_grade IN OUT NUMBER)
IS
BEGIN
    -- Check if the current grade is below 50
    IF p_grade < 50 THEN
        -- Increment the grade by 10
        p_grade := p_grade + 10;
        
        -- Ensure that the grade does not exceed 50 after increment
        IF p_grade > 50 THEN
            p_grade := 50;
        END IF;
    END IF;
    
    -- Optionally, you can print the updated grade (useful for debugging in PL/SQL)
    DBMS_OUTPUT.PUT_LINE('Updated Grade: ' || p_grade);
END;
