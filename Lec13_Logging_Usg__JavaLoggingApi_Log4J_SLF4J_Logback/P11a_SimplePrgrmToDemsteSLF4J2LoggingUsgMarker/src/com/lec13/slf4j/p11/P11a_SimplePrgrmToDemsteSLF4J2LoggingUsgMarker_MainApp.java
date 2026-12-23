package com.lec13.slf4j.p11;

/*
============================================================
PS:
============================================================

Program to demonstrate the use of SLF4J for generating
log messages with Marker .

=============================================================
Marker:
	Marker ka use log messages ko identify aur categorize karne ke liye hota hai.
	Iski help se hum kisi specific log message ko ek unique name de sakte hain, 
	taaki important log messages ko easily identify kar sakein.

Syntax
		Marker marker=MarkerFactory.getMarker("Any Message you want to display");

NOTE:
	By default, it prints log messages from `INFO` level and higher level (`WARN` and `ERROR`) from it.
	DEBUG and TRACE messages are not printed.
============================================================
THEORY: SLF4J
============================================================

1. Introduction to SLF4J:

    => SLF4J stands for Simple Logging Facade for Java.

    => SLF4J ek Logging Facade hai jo application ko
       different logging frameworks ke saath communicate
       karne ke liye common API provide karta hai.

    => Iska use application mein log messages generate
       karne ke liye kiya jata hai.

    => SLF4J khud actual logging perform nahi karta.
       Iske liye hume Logback ya Log4j2 jaise logging
       implementation ki jarurat hoti hai.


2. Main Advantage of SLF4J:

    => SLF4J ka sabse bada advantage ye hai ki hum ek
       logging implementation se doosre logging
       implementation par switch kar sakte hain without
       changing the application code.

    => For example, agar hum initially Logback use kar rahe
       hain aur baad mein Log4j2 use karna chahte hain,
       toh application code mein Logger aur LoggerFactory
       ke imports aur logging statements same reh sakte hain.

    => Hume sirf required logging implementation aur
       compatible SLF4J provider/adapter change karna hota hai.

    => Isse application code actual logging implementation
       se independent rehta hai.
	
	=>Example:

    // Initially: SLF4J + Logback

    	Logger logger = LoggerFactory.getLogger(MyClass.class);
    	logger.info("Application started successfully.");


    // Later: SLF4J + Log4j2

    	Logger logger = LoggerFactory.getLogger(MyClass.class);
    	logger.info("Application started successfully.");


    => Notice: Both codes are exactly the same.
       Only the logging implementation/provider changes
       from Logback to Log4j2 i.e
	   Iska matlab:
		- Pehle hum SLF4J + Logback use kar rahe hain.
		- Baad mein agar SLF4J + Log4j2 use karna hai, toh Java application code change nahi karna padega.
		- Logger, LoggerFactory ke imports aur logger.info() jaise statements same rahenge.
		- Sirf Logback ki dependency/provider hata kar compatible Log4j2 SLF4J provider aur required dependencies add karni hongi.
    
    Example:

            Application Code
                   |
                   v
                SLF4J
                   |
              +----+----+
              |         |
              v         v
            Logback   Log4j2
              |         |
              v         v
           Actual Logging Implementation


3. Important Classes and Packages:

    Logger:
        org.slf4j.Logger

        => Logger ek interface hai jo different logging
           methods provide karta hai.

    LoggerFactory:
        org.slf4j.LoggerFactory

        => LoggerFactory ek class hai jo Logger object
           provide karti hai.

    Logger Creation Method:
        LoggerFactory.getLogger()

        => getLogger() method ka use given class ke liye
           Logger object obtain karne ke liye hota hai.


4. Logging Levels in SLF4J:

    => SLF4J mein total 5 logging levels hote hain.

    1. ERROR:

        => Jab application mein koi serious error aata hai,
           tab ERROR level use karte hain.

        Example:
            Database connection failed.

    2. WARN:

        => Jab application mein koi unexpected situation
           hoti hai, lekin application continue kar sakti hai,
           tab WARN level use karte hain.

        Example:
            Student marks are below passing marks.

    3. INFO:

        => Application ki important activities aur normal
           execution information display karne ke liye
           INFO level use karte hain.

        Example:
            Application started successfully.

    4. DEBUG:

        => Application ki internal execution details aur
           debugging information check karne ke liye
           DEBUG level use karte hain.

        Example:
            Fetching student details from database.

    5. TRACE:

        => Application ki detailed execution information
           track karne ke liye TRACE level use karte hain.

        Example:
            Entering the main method.


5. Logging Level Priority (High to Low):

    => SLF4J mein logging levels ki priority following
       order mein hoti hai:

            ERROR
              |
            WARN
              |
            INFO
              |
            DEBUG
              |
            TRACE

    => ERROR ki priority sabse high hoti hai aur TRACE
       ki priority sabse low hoti hai.


6. Default Logging Behaviour:

    => SLF4J khud koi default logging level define nahi karta.
       Ye logging implementation aur uski configuration
       par depend karta hai.

    => Is program ke current output mein default logging
       level INFO hai.

    => Jab logging level INFO hota hai, tab INFO aur usse
       higher priority wale messages display hote hain.

    => Isliye ERROR, WARN aur INFO messages display hote hain.

    => DEBUG aur TRACE messages display nahi hote, kyunki
       inki priority INFO se lower hoti hai.


7. Important Points:

    => SLF4J mein Logger ek interface hai.

    => LoggerFactory ek class hai jo Logger object provide
       karti hai.

    => getLogger() method se Logger object obtain karte hain.

    => SLF4J ke 5 logging levels hain:
       ERROR, WARN, INFO, DEBUG and TRACE.

    => SLF4J mein JUL ki tarah SEVERE, WARNING, FINE,
       FINER aur FINEST levels nahi hote.

    => SLF4J ek Logging Facade hai, actual logging
       implementation nahi.

    => Logback aur Log4j2 jaise frameworks actual logging
       perform karte hain.

    => SLF4J ki help se hum compatible logging implementation
       change kar sakte hain without changing application code.


============================================================
*/
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public class P11a_SimplePrgrmToDemsteSLF4J2LoggingUsgMarker_MainApp {

	public static void main(String[] args) {

		// LoggerFactory ka getLogger() method current class ke liye Logger object
		// provide karta hai.
		Logger logger = LoggerFactory.getLogger(P11a_SimplePrgrmToDemsteSLF4J2LoggingUsgMarker_MainApp.class);
		System.out.println("Application started");

		// Marker
	Marker marker=		MarkerFactory.getMarker("Important");
	Marker marker2=		MarkerFactory.getMarker("critcal");

		logger.info("Application started successfully.");
		logger.debug("Debugging application execution.");
		logger.error(marker,"-An error occurred while processing the request.");
		logger.trace("Entering the main method.");
		logger.warn(marker2,"=>This is a warning message. Please check the application.");

		System.out.println("Application finished");

	}

}
