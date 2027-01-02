package com.p5.main.dao;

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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
//@Component  we can also use this
public class P5_DeleteOpertnUsgJdbcTemplateClass {

    @Autowired
    JdbcTemplate jdbcTemplate;

    // Using try-catch block

    public void deleteOperation() {

        String name = "rahul";

        try {

            String sqlQuery = "DELETE FROM studentInfo WHERE name=?";

            int rs = jdbcTemplate.update(sqlQuery, name);

            if (rs > 0) {

                System.out.println("Record Deleted successfully");

            } else {

                System.out.println("Record not Deleted");

            }

        } catch (DataAccessException e) {

            e.printStackTrace();

        }

    }

    // We can also write the method without using try-catch block.
    // JdbcTemplate internally handles SQLException and converts it
    // into unchecked DataAccessException.
    // Hence, try-catch block is not compulsory.

    /*
     *
     * public void deleteOperation() {
     *
     *     String name = "rahul";
     *
     *     String sqlQuery = "DELETE FROM studentInfo WHERE name=?";
     *
     *     int rs = jdbcTemplate.update(sqlQuery, name);
     *
     *     if (rs > 0) {
     *
     *         System.out.println("Record Deleted successfully");
     *
     *     } else {
     *
     *         System.out.println("Record not Deleted");
     *
     *     }
     *
     * }
     *
     */

}
