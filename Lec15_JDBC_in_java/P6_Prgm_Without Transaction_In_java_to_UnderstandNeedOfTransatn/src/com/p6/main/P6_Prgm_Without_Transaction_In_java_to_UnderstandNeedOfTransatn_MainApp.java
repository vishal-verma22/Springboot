
package com.p6.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/*
 * PS:
 *
 * Develop a JDBC program to insert two records
 * into the database using PreparedStatement
 * without implementing Transaction Management.
 *
 * Demonstrate the problem of partial data insertion
 * when one SQL operation executes successfully
 * and another SQL operation fails.
 *
 * Demonstrate the need for Transaction Management
 * by generating an exception during one of the
 * INSERT operations.
 */


/*

 * Main Logic:
 *
 * In this program, we are performing two INSERT
 * operations using two PreparedStatement objects.
 *
 * First, we execute the second INSERT query
 * (ps1.executeUpdate()), which successfully inserts
 * the second record into the database.
 *
 * After that, we execute the first INSERT query
 * (ps.executeUpdate()), which generates an exception
 * because the name contains 251 characters whereas
 * the database column VARCHAR(250) allows only
 * 250 characters.
 *
 * As soon as the exception occurs, control moves
 * directly to the catch block.
 *
 * Due to the default AutoCommit mode of JDBC,
 * the successfully executed second INSERT operation
 * is already committed to the database.
 *
 * Therefore, even though the first INSERT operation
 * fails, the second record remains inserted in
 * the database.
 *
 *
 * Problem:
 *
 * We want both INSERT operations to execute
 * successfully, or neither record should be inserted.
 *
 * However, without Transaction Management,
 * one operation can succeed while another fails.
 *
 * This results in partial data insertion and
 * may lead to data inconsistency.
 *
 *
 * Real-Life Example:
 *
 * Consider a banking application where we transfer
 * money from Account A to Account B.
 *
 * 1. First, money is debited from Account A.
 * 2. Then, money is credited to Account B.
 *
 * Suppose the debit operation is successful,
 * but the credit operation fails due to some error.
 *
 * In this situation, money gets deducted from
 * Account A but is not credited to Account B.
 *
 * This is an incorrect situation.
 *
 *
 * Solution:
 *
 * To resolve this problem, we use JDBC
 * Transaction Management.
 *
 * Transaction Management ensures that either
 * all database operations are completed successfully
 * or none of the operations are permanently applied.
 *
 * For this purpose, we use:
 *
 * 1. setAutoCommit(false) - To disable automatic commit.
 * 2. commit()             - To permanently save all changes.
 * 3. rollback()           - To undo all uncommitted changes.
 *
 * This approach follows the All or Nothing principle
 * and helps maintain database consistency.
 */


public class P6_Prgm_Without_Transaction_In_java_to_UnderstandNeedOfTransatn_MainApp {

    public static void main(String[] args) {

        try {

            // Step 1: Load and register MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish database connection
            String url = "jdbc:mysql://localhost:3306/summerInfo";
            String user = "root";
            String password = "data";

            Connection con = DriverManager.getConnection(url, user, password);

            // Step 3: Prepare SQL INSERT query
            String sqlQuery = "INSERT INTO student VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sqlQuery);
            PreparedStatement ps1 = con.prepareStatement(sqlQuery);

            // Step 4: Set values for first record (ps)
            ps.setInt(1, 15);
            ps.setString(2, "A".repeat(251)); // Intentionally generating error
            ps.setString(3, "A@gmail.com");

            // Step 5: Set values for second record (ps1)
            ps1.setInt(1, 16);
            ps1.setString(2, "kl");
            ps1.setString(3, "kl@gmail.com");

            // Step 6: Execute second INSERT query first
            int rs1 = ps1.executeUpdate();

            // Second record successfully inserted into database
            System.out.println("Second record inserted successfully");

            // Step 7: Execute first INSERT query
            int rs = ps.executeUpdate();

            // This statement will not execute if SQLException occurs above
            if (rs > 0 && rs1 > 0) {

                System.out.println("Both records inserted successfully");

            } else {

                System.out.println("Records not inserted due to some error");

            }

        } catch (ClassNotFoundException | SQLException e) {

            // Handle driver loading or database-related exceptions
            e.printStackTrace();

        }
    }
}
