package com.p4.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
//@Component  we cal also used this
public class P4_UpdateOpertnUsgJdbcTemplateClass {

    @Autowired
    JdbcTemplate jdbcTemplate;

    // Using try-catch block

    public void updateOperation() {

       
        String name = "sanika";
        String dept = "comp";

       
        try {

        	String sqlQuery="update studentInfo set dept=? where name=?";
            int rs = jdbcTemplate.update(sqlQuery,dept,name);

            if (rs > 0) {

                System.out.println("Record update  successfully");

            } else {

                System.out.println("Record not updated");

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
     *  public void insertOperation() {

       
        String name = "sanika";
    	String sqlQuery="update studentInfo set dept=computer where name=?";
            int rs = jdbcTemplate.update(sqlQuery,name);

            if (rs > 0) {

                System.out.println("Record update  successfully");

            } else {

                System.out.println("Record not updated");

            }
            }

     *
     */

}
