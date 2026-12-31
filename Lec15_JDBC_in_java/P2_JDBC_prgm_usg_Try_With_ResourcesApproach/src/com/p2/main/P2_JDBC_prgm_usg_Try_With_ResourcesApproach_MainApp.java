package com.p2.main;
// Recommended in industry
/*
 * PS:
 *
 * Develop a JDBC program to delete a record
 * from the database using PreparedStatement
 * and Scanner JDBC resource management using
 * Try-With-Resources Approach..
 *
 *
 * Automatically close JDBC resources after
 * their execution is completed.
 *
 * Handle SQL exceptions and ensure proper
 * resource management.
 */
/*
 * Try-With-Resources Approach:
 *
 * 1. Try-With-Resources Java 7 mein introduce hua tha.
 *
 * 2. Iska use resources ko automatically close karne
 *    ke liye hota hai jab unka kaam complete ho jata hai.
 *
 * 3. try() ke andar wahi resources declare karte hain
 *    jinhe hum chahte hain ki Java automatically close kare.
 *
 * 4. Resource ki class AutoCloseable ya Closeable
 *    interface implement karni chahiye.
 *
 * 5. JDBC resources ke examples:
 *    Connection, Statement, PreparedStatement
 *    aur ResultSet.
 *
 * 6. Resources ko manually close karne ke liye
 *    finally block likhne ki zarurat nahi hoti.
 *
 * 7. Agar exception bhi aa jaye, tab bhi Java
 *    resources ko automatically close karta hai.
 *
 * 8. Resources reverse order mein close hote hain.
 *
 * 9. Jo resource last mein declare hota hai,
 *    woh sabse pehle close hota hai.
 *
 * Advantages:
 *
 * 1. Resources automatically close ho jaate hain.
 * 2. Manually resources close nahi karne padte.
 * 3. Resource leak hone ke chances kam ho jaate hain.
 * 4. Code simple aur readable ban jata hai.
 * 5. Exception aane par bhi resources close ho jaate hain.
 *
 * Example:
 *
 * try (
 *     Connection con = DriverManager.getConnection(url, user, password);
 *     PreparedStatement ps = con.prepareStatement(sqlQuery);
 * ) {
 *     // Main Logic
 * }
 *
 * Note:
 *
 * 1. Sirf wahi resources try() ke andar declare
 *    kar sakte hain jo AutoCloseable ya Closeable
 *    interface implement karte hain.
 *
 * 2. Scanner ko bhi try() ke andar declare kar sakte hain,
 *    lekin Scanner(System.in) close karne se System.in
 *    bhi close ho jata hai.
 *
 * 3. JDBC mein Connection, PreparedStatement aur
 *    ResultSet ko commonly Try-With-Resources se
 *    manage kiya jata hai.
 *    
 * 4. Agar koi class AutoCloseable ya Closeable
 *    interface implement nahi karti hai, toh uska
 *    object try() ke andar declare nahi kar sakte.
 *
 * 5. Aisa karne par Compile-Time Error aata hai.
 *
 * 6. Kyunki Java ko automatically resource close
 *    karne ke liye close() method chahiye hota hai.
 *
 * 7. Isliye resource ki class ko AutoCloseable
 *    ya Closeable interface implement karna zaroori hai.
 
 *
 * Main Difference:
 *
 * Try-Catch-Finally:
 		Resources ko manually close karna padta hai.
 *
 * Try-With-Resources:
 		Resources automatically close ho jaate hain.
 * 
 
 *
 * 
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class P2_JDBC_prgm_usg_Try_With_ResourcesApproach_MainApp {

	public static void main(String[] args) {

		try {

			String url = "jdbc:mysql://localhost:3306/marriageInfo";
			String user = "root";
			String password = "data";
			Class.forName("com.mysql.cj.jdbc.Driver");
			String sqlQuery = "delete from person where id=?";

			try (Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement(sqlQuery);
					Scanner sc = new Scanner(System.in);) {

				System.out.println("Enter id you want to delete");

				int id = sc.nextInt();

				ps.setInt(1, id);
				int r = ps.executeUpdate();

				if (r > 0) {

					System.out.println("Delete succcessfully with id: " + id);
				} else {

					System.out.println("Id does not exist:" + id);

				}

			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();

		}
	}

}
