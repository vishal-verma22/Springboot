package com.p5.main;

/*
 * PS:
 *
 * Develop a JDBC program using Batch Updation with Statement.
 *
 * Perform multiple SQL operations such as
 * INSERT, UPDATE and DELETE in a single batch.
 *
 * Execute all batch operations using executeBatch()
 * and display the execution results.
 *
 * Handle SQL exceptions and ensure proper
 * resource management.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class P4_JDBC_Usg_BatchUpdation_With_Statement {

	public static void main(String[] args) {

		Connection con = null;
		Statement st = null;
		String url = "jdbc:mysql://localhost:3306/marriageInfo";
		String user = "root";
		String password = "data";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(url, user, password);
			st = con.createStatement();

			/*
			 // =>Inserting Same Query st.
			 * addBatch("insert into person values(101, 'Rahul', 23, 6562354, 'rahul101@gmail.com')"
			 * ); st.
			 * addBatch("insert into person values(101, 'vinay', 24, 3562354, 'vinay101@gmail.com')"
			 * ); st.
			 * addBatch("insert into person values(101, 'soham', 27, 6562354, 'soham101@gmail.com')"
			 * );
			 * 
			 * 
			 */
			st.addBatch("delete from person where id=101");

			st.addBatch("insert into person values(101, 'Rahul', 25, 8562354, 'rahul101@gmail.com')");
			st.addBatch("update person set name='Amit' where id=2");

			int[] result = st.executeBatch();

			System.out.println("Batch executed successfully");

			for (int r : result) {
				System.out.println(r);
			}

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();

		} finally {

			try {
				if (st != null | con != null)
					st.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}

}
