/*
 * PS:
 *
 * Develop a JDBC program to insert a record
 * into the database using PreparedStatement and Scanner.
 *
 * industry-standard JDBC  Development Approach for resource management:
 *
 * 1. Try-Catch-Finally Approach:
 *    Manually close resources in finally block.
 *
 * 2. Try-With-Resources Approach:
 *    Automatically close resources.
 *
 * 3. Utility Class Approach:
 *    Create a separate utility class to manage and close
 *    JDBC resources.
 *
 * Handle JDBC resources efficiently and ensure proper
 * resource closing.
 */

package com.p1.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P1_JdbcPrgmUsgTryCatchFinallyBlock_IndusrtyStyleApproachMainApp {

	public static void main(String[] args) {

		SpringApplication.run(P1_JdbcPrgmUsgTryCatchFinallyBlock_IndusrtyStyleApproachMainApp.class, args);

		String url = "jdbc:mysql://localhost:3306/marriageInfo";
		String user = "root";
		String password = "data";

		Connection con = null;
		PreparedStatement ps = null;

		try {

			// 1. Load and Register the Driver

			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Establish Connection with DB

			con = DriverManager.getConnection(url, user, password);
			System.out.println("Success");

			String sqlQuery = "insert into person values(?,?,?,?,?)";

			Scanner sc = new Scanner(System.in);

			System.out.println("Enter Id:");
			int id = sc.nextInt();
			sc.nextLine(); // Consume leftover newline

			System.out.println("Enter Name:");
			String name = sc.nextLine();

			System.out.println("Enter Age:");
			int age = sc.nextInt();

			System.out.println("Enter Mobile No:");
			String mobileNo = sc.next();

			System.out.println("Enter Email:");
			String email = sc.next();

			// 3. Create PreparedStatement

			ps = con.prepareStatement(sqlQuery);

			// 4. Set Parameters

			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, age);
			ps.setString(4, mobileNo);
			ps.setString(5, email);

			// 5. Execute Query

			int result = ps.executeUpdate();

			// 6. Process Result

			if (result > 0) {

				System.out.println("Record inserted");

			} else {

				System.out.println("Failed to insert Record");

			}

		} catch (SQLIntegrityConstraintViolationException e) {
			System.out.println("Duplicate ID! Record already exists.");

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();

		} finally {

			// 7. Close Resources

			try {

				if (ps != null) {
					ps.close();
				}

				if (con != null) {
					con.close();
				}

			} catch (SQLException e) {

				e.printStackTrace();

			}
		}
	}
}
