package com.p3.main;

/*
 * PS:
 *
 * Develop a Spring Boot JDBC application to insert a
 * record into the database using JdbcTemplate.
 *
 * Demonstrate INSERT operation using the update() method
 * with and without a try-catch block.
 *
 * Handle database exceptions using DataAccessException.
 *
 * Verify the insertion by checking the number of
 * affected rows returned by the update() method.
 */

/*
 * Note:
 *
 * Even when we use JdbcTemplate, we have to provide
 * database configuration properties using spring.datasource
 * in the application.properties file.
 *
 * This is because JdbcTemplate internally depends on
 * the DataSource interface to establish a database connection.
 *
 * Spring Boot automatically configures the DataSource
 * and JdbcTemplate using these properties.
 *
 * Hence, we use spring.datasource properties, not
 * spring.jdbctemplate properties.
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p3.main.dao.P3_CreateOpertnUsgJdbcTemplateClass;

@SpringBootApplication
public class P3_PrgmUsgJdbcTemplateClassToDemonstreCreateOpertnMainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication
				.run(P3_PrgmUsgJdbcTemplateClassToDemonstreCreateOpertnMainApp.class, args);

		P3_CreateOpertnUsgJdbcTemplateClass stud = context.getBean(P3_CreateOpertnUsgJdbcTemplateClass.class);

		stud.insertOperation();
	}
	
	
	

}
