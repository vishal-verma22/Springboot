package com.p8.main;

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
