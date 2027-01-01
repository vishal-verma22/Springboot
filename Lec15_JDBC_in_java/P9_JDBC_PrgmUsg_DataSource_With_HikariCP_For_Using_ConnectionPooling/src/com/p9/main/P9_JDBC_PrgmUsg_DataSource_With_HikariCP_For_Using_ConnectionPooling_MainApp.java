package com.p9.main;

/*
 * PS:
 *
 * Develop a JDBC program to insert a record into the
 * MySQL database using HikariCP DataSource so we can
 * use  connection pooling .
 * 
 * NOTE:
 * 	Need both JDBC and HikariCP jar files 

 */

/*
 * Main Logic:
 *
 * 1. HikariConfig:
 *    It is used to configure the HikariCP connection pool.
 *
 * 2. setJdbcUrl():
 *    It specifies the database URL to establish a connection.
 *
 * 3. setUsername() and setPassword():
 *    They specify the database login credentials.
 *
 * 4. setMaximumPoolSize(10):
 *    It defines the maximum number of connections allowed
 *    in the connection pool.
 *
 * 5. HikariDataSource:
 *    It creates and manages the connection pool using
 *    the configuration provided by HikariConfig.
 *
 * 6. getConnection():
 *    It obtains an available connection from the pool.
 *
 *
 * 7. Connection Pooling:
 *    When con.close() is called, the connection is
 *    returned to the pool instead of being destroyed.
 *
 * 8. HikariDataSource:
 *     It manages and reuses database connections,
 *     improving application performance.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class P9_JDBC_PrgmUsg_DataSource_With_HikariCP_For_Using_ConnectionPooling_MainApp {

	public static void main(String[] args) {

		// MysqlDataSource

		HikariConfig config = new HikariConfig();
		config.setJdbcUrl("jdbc:mysql://localhost:3306/summerInfo");
		config.setUsername("root");
		config.setPassword("data");
		config.setMaximumPoolSize(10);
		config.setMinimumIdle(5);
		

		HikariDataSource dataSource = new HikariDataSource(config);

		/*
		 * we can also do by like this
		 * dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/summerInfo");
		 * dataSource.setUsername("root"); dataSource.setPassword("data");
		 * 
		 */

		try {
			Connection con = dataSource.getConnection();

			String sqlQuery = "INSERT INTO student VALUES (?, ?, ?)";

			PreparedStatement ps = con.prepareStatement(sqlQuery);

			ps.setInt(1, 78);
			ps.setString(2, "sony");
			ps.setString(3, "sony@gmail.com");

			int rs = ps.executeUpdate();

			if (rs > 0) {
				System.out.println("Record Inserted Successfully");
			} else {
				System.out.println("Record Not Inserted");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
