package com.lec13.main;

/*
PS:

USE CASE OF LOGGER API IN REAL WORLD
	Program to demonstrate Java Logging API by printing numbers
	from 1 to 10000 and tracking the total execution time using
	Logger and Level classes.
*/


import java.util.logging.Level;
import java.util.logging.Logger;

public class P5_PrgmToPrint1To10000NumbersByTrackingExecutionTimeUsgJavaLoggingApiMainApp {

    public static void main(String[] args) {

    Logger logger= Logger.getLogger(P5_PrgmToPrint1To10000NumbersByTrackingExecutionTimeUsgJavaLoggingApiMainApp.class.getName());
     
    	// Program start hone ka time capture karenge
        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= 10000; i++) {
            System.out.println(i);
        }

        // Program complete hone ke baad time capture karenge
        long endTime = System.currentTimeMillis();

        // Total execution time calculate karenge
        long totalTime = endTime - startTime;

        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + endTime);
        //System.out.println("Total Execution Time: " + totalTime + " milliseconds");

        
    	logger.log(Level.INFO,"Total Execution Time: " + totalTime + " milliseconds");

    }
}