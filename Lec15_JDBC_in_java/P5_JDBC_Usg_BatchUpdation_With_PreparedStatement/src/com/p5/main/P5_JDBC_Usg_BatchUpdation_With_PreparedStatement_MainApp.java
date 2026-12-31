package com.p5.main;
/*
 * PS:
 *
 * Develop a JDBC program to demonstrate Batch
 * Updation using PreparedStatement.
 *
 * Insert multiple records into the database
 * using a single parameterized SQL query.
 *
 * Add multiple sets of parameter values to the
 * batch using addBatch() method.
 *
 * Execute all batch operations using executeBatch()
 * and display the execution results.
 *
 * Handle SQL exceptions and ensure proper
 * resource management.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class P5_JDBC_Usg_BatchUpdation_With_PreparedStatement_MainApp {

	public static void main(String[] args) {
		

		 Connection con = null;
		 PreparedStatement ps = null;
		
		
		String url = "jdbc:mysql://localhost:3306/marriageInfo";
		String user = "root";
		String password = "data";


		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(url, user, password);
            String sqlQuery = "insert into person values(?, ?, ?, ?, ?)";
            
				ps = con.prepareStatement(sqlQuery);
			
		    // First Record
            ps.setInt(1, 101011);
            ps.setString(2, "Rahul");
            ps.setInt(3, 25);
            ps.setLong(4, 8562354);
            ps.setString(5, "rahul101@gmail.com");
            ps.addBatch();

            // Second Record
            ps.setInt(1, 102021);
            ps.setString(2, "Amit");
            ps.setInt(3, 24);
            ps.setLong(4, 8562355);
            ps.setString(5, "amit@gmail.com");
            ps.addBatch();

            // Third Record
            ps.setInt(1, 100331);
            ps.setString(2, "Vishal");
            ps.setInt(3, 22);
            ps.setLong(4, 8562356);
            ps.setString(5, "vishal101@gmail.com");
            ps.addBatch();
            
         int[] res=  ps.executeBatch();
         
         for(int i=0;i<res.length;i++) {
        	 
        	 System.out.println(res[i]);
         }
			
		} catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}finally {

            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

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
