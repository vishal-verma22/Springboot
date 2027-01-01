package com.p8.main;

/*
 * PS:
 *
 * Develop a JDBC program to insert a record into the
 * MySQL database using DataSource and MysqlDataSource
 * with PreparedStatement.
 */
/*
 * Advantages of DataSource over DriverManager:
 *
 * 1. Connection Pooling: Reuses existing connections
 *    to improve application performance.
 *
 * 2. Easy Configuration: Database details can be
 *    configured separately using setter methods.
 *
 * 3. Flexibility: Makes database connection management
 *    easier and more flexible.
 *
 * 4. JNDI Support: DataSource can be obtained using JNDI
 *    in enterprise applications.
 *
 * 5. Enterprise Applications: Suitable for managing
 *    database connections in large applications.
 */
/*
 * Main Logic:
 *
 * 1. MysqlDataSource is used instead of DriverManager
 *    to establish a database connection.
 *
 * 2. setURL(), setUser() and setPassword() are used
 *    to configure database connection details.
 *
 * 3. getConnection() is used to establish the connection.
 *
 * 4. PreparedStatement is used to execute the INSERT query.
 *
 * 5. executeUpdate() executes the query and returns
 *    the number of affected rows.
 *
 * 6. Finally, close() is used to close the connection.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.mysql.cj.jdbc.MysqlDataSource;

public class P8_Prgm_Usg_DataSource_With_MysqlDataSource_MainApp {

	public static void main(String[] args) {
		Connection con = null;
		try {
			MysqlDataSource dataSource = new MysqlDataSource();
			dataSource.setURL("jdbc:mysql://localhost:3306/summerInfo");
			dataSource.setUser("root");
			dataSource.setPassword("data");

			con = dataSource.getConnection();

			String sqlQuery = "INSERT INTO student VALUES (?, ?, ?)";

			PreparedStatement ps = con.prepareStatement(sqlQuery);

			ps.setInt(1, 69);
			ps.setString(2, "Vishal");
			ps.setString(3, "vishal@gmail.com");

			int rs = ps.executeUpdate();

			if (rs > 0) {
				System.out.println("Record Inserted Successfully");
			} else {
				System.out.println("Record Not Inserted");
			}

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			try {
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}
}
