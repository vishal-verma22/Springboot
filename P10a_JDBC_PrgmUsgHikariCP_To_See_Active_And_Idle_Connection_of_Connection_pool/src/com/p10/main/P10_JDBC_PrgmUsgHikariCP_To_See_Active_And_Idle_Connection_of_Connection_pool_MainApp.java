package com.p10.main;
/*
 * PS:
 *
 * Develop a JDBC program using HikariCP and MBeanServer
 * to create multiple database connections and monitor
 * the Active, Idle and Total connections available
 * in the connection pool.
 *
 * Demonstrate connection pooling by obtaining multiple
 * connections using getConnection() and monitoring
 * their statistics through JMX.
 */

/*
 * Main Logic:
 *
 * 1. HikariConfig is used to configure the HikariCP connection pool.
 *
 * 2. HikariDataSource creates and manages the connection pool.
 *
 * 3. setMaximumPoolSize(10) allows a maximum of 10 connections
 *    in the connection pool.
 *
 * 4. Multiple Connection objects are created manually using
 *    getConnection() to obtain connections from the pool.
 *
 * 5. MBeanServer is used to register and monitor the HikariCP pool.
 *
 * 6. getPlatformMBeanServer() obtains the JVM platform MBeanServer.
 *
 * 7. ObjectName identifies the HikariCP connection pool in JMX.
 *
 * 8. registerMBean() registers HikariPoolMXBean with MBeanServer.
 *
 * 9. getAttribute() retrieves connection pool statistics.
 *
 * 10. ActiveConnections shows currently used connections.
 *
 * 11. IdleConnections shows available connections in the pool.
 *
 * 12. TotalConnections shows the total connections in the pool.
 *
 * 13. Closing connections returns them to the HikariCP pool
 *     for future reuse.
 *
 */

import java.lang.management.ManagementFactory;
import java.sql.Connection;

import javax.management.MBeanServer;
import javax.management.ObjectName;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class P10_JDBC_PrgmUsgHikariCP_To_See_Active_And_Idle_Connection_of_Connection_pool_MainApp {

	public static void main(String[] args) {

		// HikariConfig is used to configure the HikariCP connection pool.
		HikariConfig config = new HikariConfig();

		// Database URL, username and password configure kar rahe hain.
		config.setJdbcUrl("jdbc:mysql://localhost:3306/summerInfo");
		config.setUsername("root");
		config.setPassword("data");

		// Connection pool mein maximum 10 connections allow honge.
		config.setMaximumPoolSize(10);

		// HikariDataSource config ki help se connection pool create aur manage karta
		// hai.
		try (HikariDataSource dataSource = new HikariDataSource(config)) {

			// getConnection() pool se ek available connection obtain karta hai.
			try (	Connection con1 = dataSource.getConnection();
					Connection con2 = dataSource.getConnection();
					Connection con3 = dataSource.getConnection();
					Connection con4 = dataSource.getConnection();
					Connection con5 = dataSource.getConnection();
					Connection con6 = dataSource.getConnection();
					Connection con7 = dataSource.getConnection();
					Connection con8 = dataSource.getConnection();
					Connection con9 = dataSource.getConnection();
					//Connection con10 = dataSource.getConnection();
					) {

				// MBeanServer JVM ka platform MBeanServer obtain karta hai.
				// Iska use HikariCP connection pool ko JMX ke through monitor karne ke liye
				// hota hai.
				MBeanServer mBeanServer = ManagementFactory.getPlatformMBeanServer();

				// ObjectName HikariCP pool ko uniquely identify karne ke liye use hota hai.
				// getPoolName() se current connection pool ka name obtain karte hain.
				ObjectName poolObjectName = new ObjectName(
						"com.zaxxer.hikari:type=Pool (" + dataSource.getPoolName() + ")");

				// HikariPoolMXBean ko MBeanServer ke andar register kar rahe hain.
				// Iske baad hum JMX ke through pool ki statistics access kar sakte hain.
				mBeanServer.registerMBean(dataSource.getHikariPoolMXBean(), poolObjectName);

				// Connection pool ka name display kar rahe hain.
				System.out.println("Pool Name: " + dataSource.getPoolName());

				// Currently kitne connections use ho rahe hain, woh display karta hai.
				System.out.println(
						"Active Connections: " + mBeanServer.getAttribute(poolObjectName, "ActiveConnections"));

				// Pool mein kitne connections available aur unused hain, woh display karta hai.
				System.out.println("Idle Connections: " + mBeanServer.getAttribute(poolObjectName, "IdleConnections"));

				// Pool mein total kitne connections hain (Active + Idle), woh display karta
				// hai.
				System.out
						.println("Total Connections: " + mBeanServer.getAttribute(poolObjectName, "TotalConnections"));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}