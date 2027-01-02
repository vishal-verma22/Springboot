package com.p1.main;

/*
 * PS:
 	In this prgm  Only aim to check how to get connection from DataSource interface

 * Develop a Spring Boot JDBC application using the
 * DataSource interface to establish a database connection.
 *

 * By default, Spring Boot DataSource interface ke liye
 * HikariDataSource class (com.zaxxer.hikari.HikariDataSource)
 * ko use karta hai.
 *
 * Spring Boot ise automatically configure karta hai,
 * isliye hume manually HikariDataSource configure karne
 * ki zarurat nahi padti.
 * 
 *
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p1.main.dbconnection.P1_CheckDatabaseConnection;

@SpringBootApplication
public class P1_SpringBootWithJdbcUsgDataSourceInterfaceWithHikariCpDefaultSpringBootImplementationMainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(
				P1_SpringBootWithJdbcUsgDataSourceInterfaceWithHikariCpDefaultSpringBootImplementationMainApp.class,
				args);
		P1_CheckDatabaseConnection con = context.getBean(P1_CheckDatabaseConnection.class);
		con.getConnection();
	}

}
