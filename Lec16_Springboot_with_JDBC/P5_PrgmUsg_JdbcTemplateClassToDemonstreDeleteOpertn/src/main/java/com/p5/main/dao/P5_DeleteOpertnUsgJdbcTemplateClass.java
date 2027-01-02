package com.p5.main.dao;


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
