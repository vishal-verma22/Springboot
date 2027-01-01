package com.p10.main;

/*
 * PS:
 *
 * Develop a JDBC program using HikariCP and MBeanServer
 * to monitor the Active, Idle and Total connections
 * available in the connection pool.
 */

/*
 * Main Logic:
 *
 * 1. HikariConfig is used to configure the HikariCP connection pool.
 *
 * 2. HikariDataSource creates and manages the connection pool.
 *
 * 3. getConnection() obtains a connection from the pool.
 *
 * 4. MBeanServer is used to register and monitor the HikariCP pool.
 *
 * 5. getPlatformMBeanServer() obtains the JVM platform MBeanServer.
 *
 * 6. ObjectName identifies the HikariCP connection pool in JMX.
 *
 * 7. registerMBean() registers HikariPoolMXBean with MBeanServer.
 *
 * 8. getAttribute() retrieves connection pool statistics.
 *
 * 9. ActiveConnections shows currently used connections.
 *
 * 10. IdleConnections shows available connections in the pool.
 *
 * 11. TotalConnections shows the total connections in the pool.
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

		// HikariDataSource config ki help se connection pool create aur manage karta hai.
		try (HikariDataSource dataSource = new HikariDataSource(config)) {

			// getConnection() pool se ek available connection obtain karta hai.
			try (Connection con = dataSource.getConnection()) {

				// MBeanServer JVM ka platform MBeanServer obtain karta hai.
				// Iska use HikariCP connection pool ko JMX ke through monitor karne ke liye hota hai.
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
				System.out.println(
						"Idle Connections: " + mBeanServer.getAttribute(poolObjectName, "IdleConnections"));

				// Pool mein total kitne connections hain (Active + Idle), woh display karta hai.
				System.out.println(
						"Total Connections: " + mBeanServer.getAttribute(poolObjectName, "TotalConnections"));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}