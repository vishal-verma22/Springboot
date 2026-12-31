package com.p3.main;

// Recommended in industry
/*
 * PS:
 *
 * Develop a JDBC program to delete a record
 * from the database using PreparedStatement
 * and Scanner & JDBC resource management using
 * Utility Class Approach.
 *
 * Create a separate utility class to establish
 * and close the database connection.
 *
 * Handle SQL exceptions and ensure proper
 * resource management.
 */

/*
 * Utility Class Approach:
 *
 * 1. Common JDBC functionality ko separate utility
 *    class mein maintain karte hain.
 *
 * 2. Database connection establish karne ke liye
 *    utility class mein getConnection() method banate hain.
 *
 * 3. Main class mein utility class ke method ko call
 *    karke database connection obtain karte hain.
 *
 * 4. Database connection ko close karne ke liye
 *    closeConnection() method banate hain.
 *
 * 5. Isse database connection ka code baar-baar
 *    likhne ki zarurat nahi hoti.
 *
 * 6. Code reusable, organized aur maintainable banta hai.
 *
 * 7. JDBC resources ko properly close karna zaroori hai.
 *
 * Advantages:
 *
 * 1. Database connection ka code reusable hota hai.
 * 2. Code duplication reduce hota hai.
 * 3. Database connection management centralized hota hai.
 * 4. Code maintain karna easy hota hai.
 */



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.p3.utility.P3_JDBC_Utility;

public class P3_JDBC_prgm_usg_UtilityClassApproach_MainApp {

	public static void main(String[] args) {
		PreparedStatement ps =null; 

		try {
			Connection con = P3_JDBC_Utility.getConnection();

			String sqlQuery = "delete from person where id=?";

			ps= con.prepareStatement(sqlQuery);
			Scanner sc = new Scanner(System.in);
			{

				System.out.println("Enter id you want to delete");

				int id = sc.nextInt();

				ps.setInt(1, id);
				int r = ps.executeUpdate();

				if (r > 0) {

					System.out.println("Delete succcessfully with id: " + id);
				} else {

					System.out.println("Id does not exist:" + id);

				}

			}
		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			  try {
			        if (ps != null) {
			            ps.close();
			        }
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }


			P3_JDBC_Utility.closeConnection();

		}

	}
}
