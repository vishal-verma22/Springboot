package com.p7.main;

/*
 * PS:
 *
 * Develop a JDBC program to demonstrate transaction
 * management using PreparedStatement.
 *
 * 1. Disable AutoCommit using setAutoCommit(false).
 * 2. Execute multiple INSERT operations.
 * 3. Use commit() to permanently save records when
 *    all operations execute successfully.
 * 4. Use rollback() to undo all operations if any
 *    operation fails.
 * 5. Handle SQLException and NullPointerException
 *    scenarios by checking the Connection object.
 *   
 Transaction Management command provided by Java
 =>setAutoCommit():-
 	By default, setAutoCommit(true) is enabled, so every query
 	is automatically saved permanently in the DB.
 	To disable this, we use setAutoCommit(false), so all
 	SQL operations remain temporary until commit() or rollback().

 =>commit() permanently saves all SQL operations in the DB.

 =>rollback() cancels all SQL operations performed in the
   current transaction if any operation fails.
   
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class P7_Prgm_Usg_Transaction_In_java_MainApp {

	public static void main(String[] args) {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			String url = "jdbc:mysql://localhost:3306/summerInfo";
			String user = "root";
			String password = "data";

			con = DriverManager.getConnection(url, user, password);
			// By default, setAutoCommit(true) is enabled, so every query
			// is automatically saved permanently in the DB.
			// To disable this, we use setAutoCommit(false), so all
			// SQL operations remain temporary store in db .
			con.setAutoCommit(false);

			String sqlQuery = "INSERT INTO student VALUES (?, ?, ?)";

			PreparedStatement ps = con.prepareStatement(sqlQuery);
			PreparedStatement ps1 = con.prepareStatement(sqlQuery);

			ps.setInt(1, 22);
			ps.setString(2, "mm".repeat(251)); // Intentionally generating error
			ps.setString(3, "mm@gmail.com");

			ps1.setInt(1, 65);
			ps1.setString(2, "kartik");
			ps1.setString(3, "kartik@gmail.com");

			int rs1 = ps1.executeUpdate();
			int rs = ps.executeUpdate();

			if (rs > 0 && rs1 > 0) {
				// commit() permanently saves all SQL operations in the DB.

				con.commit();
				System.out.println("Both records inserted successfully");

			} else {
				// rollback() cancels all SQL operations performed in the
				// current transaction if any operation fails.
				con.rollback();
				System.out.println("Records not inserted due to some error");
			}

		} catch (ClassNotFoundException | SQLException e) {

			if (con != null) { // Checking whether connection is available or not

				try {
					con.rollback();
				} catch (SQLException a) {
					a.printStackTrace();
				}
			}

			e.printStackTrace();
		}
	}
}