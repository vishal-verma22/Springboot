package com.p5.main;


/*
 * PS:
 *
 * Develop a Spring Boot JDBC application to delete
 * an existing record from the database using JdbcTemplate.
 *
 * Perform the DELETE operation using the update() method
 * with and without a try-catch block.
 *
 * Handle database exceptions using DataAccessException.
 *
 * Verify the delete operation by checking the number of
 * affected rows returned by the update() method.
 *
 *
 * Note:
 *
 * 1. JdbcTemplate uses the update() method for INSERT,
 *    UPDATE and DELETE operations.
 *
 * 2. The update() method returns an integer value
 *    representing the number of affected rows.
 *
 * 3. JdbcTemplate internally handles SQLException and
 *    converts it into unchecked DataAccessException.
 *
 * 4. Therefore, try-catch is not compulsory, but we can
 *    use it to handle DataAccessException.
 *
 * 5. Even when using JdbcTemplate, database properties
 *    must be configured using spring.datasource in
 *    application.properties.
 *
 * 6. Spring Boot automatically configures DataSource
 *    and JdbcTemplate using these properties.
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p5.main.dao.P5_DeleteOpertnUsgJdbcTemplateClass;

@SpringBootApplication
public class P5_PrgmUsgJdbcTemplateClassToDemonstreUpdateOpertnMainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication
				.run(P5_PrgmUsgJdbcTemplateClassToDemonstreUpdateOpertnMainApp.class, args);

		P5_DeleteOpertnUsgJdbcTemplateClass stud = context.getBean(P5_DeleteOpertnUsgJdbcTemplateClass.class);

		stud.deleteOperation();
	}
	
	
	

}
