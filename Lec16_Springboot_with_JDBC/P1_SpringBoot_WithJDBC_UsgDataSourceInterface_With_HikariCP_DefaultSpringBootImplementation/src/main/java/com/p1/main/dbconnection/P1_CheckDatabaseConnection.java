package com.p1.main.dbconnection;

// DataBase connection checking class

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class P1_CheckDatabaseConnection {

	@Autowired
	private DataSource dataSource;

	public void getConnection() {
		try {
			Connection con = dataSource.getConnection();

			System.out.println("Connection Established");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
