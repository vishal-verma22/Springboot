package com.p2.main;
/*
 * PS:
 *
 * Develop a Spring Boot JDBC application to establish
 * a database connection using the DataSource interface.
 *
 * Retrieve the DataSource object through JdbcTemplate
 * and use the getConnection() method of DataSource
 * interface to establish the database connection.
 * 
 *Spring Boot automatically configures JdbcTemplate,
 *so we do not need to create or configure it manually.
 *
 *
 * Verify the connection by displaying a success message.
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p2.main.dbconnection.P1_CheckDatabaseConnection;

@SpringBootApplication
public class P2_SpringBootWithJDBCToRetrivetDataSourceObject_From_JdbcTemplate_MainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(
				P2_SpringBootWithJDBCToRetrivetDataSourceObject_From_JdbcTemplate_MainApp.class,
				args);
		P1_CheckDatabaseConnection con = context.getBean(P1_CheckDatabaseConnection.class);
		con.getConnection();
	}

}
