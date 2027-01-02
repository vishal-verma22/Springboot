package com.p4.main;
/*
 * PS:
 *
 * Develop a Spring Boot JDBC application to update
 * an existing record in the database using JdbcTemplate.
 *
 * Perform the UPDATE operation using the update() method
 * with and without a try-catch block.
 *
 * Handle database exceptions using DataAccessException.
 *
 * Verify the update operation by checking the number of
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

import com.p4.main.dao.P4_UpdateOpertnUsgJdbcTemplateClass;

@SpringBootApplication
public class P4_PrgmUsgJdbcTemplateClassToDemonstreUpdateOpertnMainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication
				.run(P4_PrgmUsgJdbcTemplateClassToDemonstreUpdateOpertnMainApp.class, args);

		P4_UpdateOpertnUsgJdbcTemplateClass stud = context.getBean(P4_UpdateOpertnUsgJdbcTemplateClass.class);

		stud.updateOperation();
	}
	
	
	

}
