package com.p2.main.dbconnection;

// DataBase connection checking class 

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class P1_CheckDatabaseConnection {

	
	private DataSource dataSource;
	
	@Autowired 
	private JdbcTemplate jdbcTemplate;


	public void getConnection() {
		

		 dataSource= jdbcTemplate.getDataSource();
		try {
			Connection con = dataSource.getConnection();

			System.out.println("Connection Established");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
