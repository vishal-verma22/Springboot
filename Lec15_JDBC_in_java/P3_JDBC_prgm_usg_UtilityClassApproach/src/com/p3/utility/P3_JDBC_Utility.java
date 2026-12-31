package com.p3.utility;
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
import java.sql.DriverManager;
import java.sql.SQLException;

public class P3_JDBC_Utility {
	static Connection con = null;

	public static Connection getConnection() {
		String url = "jdbc:mysql://localhost:3306/marriageInfo";
		String user = "root";
		String password = "data";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, user, password);
			System.out.println("Database connection established");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}

	public static void closeConnection() {

		try {
			if (con != null) {

				con.close();
			}

		} catch (SQLException e) {
			e.printStackTrace();

		}

	}

}
