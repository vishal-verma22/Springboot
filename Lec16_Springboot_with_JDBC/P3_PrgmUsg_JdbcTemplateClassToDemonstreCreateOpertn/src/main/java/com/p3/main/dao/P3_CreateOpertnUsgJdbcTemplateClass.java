package com.p3.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
//@Component  we cal also used this
public class P3_CreateOpertnUsgJdbcTemplateClass {

    @Autowired
    JdbcTemplate jdbcTemplate;

    // Using try-catch block

    public void insertOperation() {

        String name = "sanika";
        String dept = "ds";
        int age = 25;

        try {

        	String sqlQuery="INSERT INTO studentInfo VALUES(?,?,?)";
            int rs = jdbcTemplate.update(sqlQuery,
                    name, age, dept);

            if (rs > 0) {

                System.out.println("Record inserted successfully");

            } else {

                System.out.println("Record not inserted");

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
     * public void insertOperation() {
     *
     *     String name = "vishal";
     *     String dept = "computer";
     *     int age = 20;
     *
     *     int rs = jdbcTemplate.update(
     *             "INSERT INTO studentInfo VALUES(?,?,?)",
     *             name, age, dept);
     *
     *     if (rs > 0) {
     *
     *         System.out.println("Record inserted successfully");
     *
     *     } else {
     *
     *         System.out.println("Record not inserted");
     *
     *     }
     *
     * }
     *
     */

}
