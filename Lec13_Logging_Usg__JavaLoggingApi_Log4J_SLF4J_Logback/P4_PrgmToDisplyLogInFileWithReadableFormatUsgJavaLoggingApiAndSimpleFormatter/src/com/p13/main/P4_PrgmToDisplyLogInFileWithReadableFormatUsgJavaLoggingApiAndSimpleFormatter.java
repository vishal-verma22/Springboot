
package com.p13.main;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/*

 * PS:
 * Program to demonstrate Logging API using Java Logging API,
 * i.e., Logger, FileHandler and SimpleFormatter classes of
 * java.util.logging package, to store log messages in a file
 * in readable format with the use of setLevel() method.
 
 *
 * ============================================================
 *                       LOGGING IN JAVA
 * ============================================================
 *
 * => Logging is a process of recording information about
 *    the execution of an application.
 *
 * => It helps developers to monitor application activities,
 *    identify errors, debug problems and track important events.
 *
 * => Instead of using System.out.println() for every message,
 *    we can use the Logging API to generate log messages with
 *    different severity levels.
 *
 * => Java provides a built-in Logging API through the
 *    java.util.logging package.
 *
 *
 * ============================================================
 *       DIFFERENT WAYS TO GENERATE / PRINT LOG MESSAGES
 * ============================================================
 *
 * 1. Using log() method:
 *    -> Used to generate log messages by specifying the
 *       logging level and message.
 *
 *    Syntax:
 *    logger.log(Level.SEVERE, "Error message");
 *
 *
 * 2. Using severe() method:
 *    -> Used to generate SEVERE level log messages.
 *
 *    Syntax:
 *    logger.severe("Server is not responding");
 *
 *
 * 3. Using warning() method:
 *    -> Used to generate WARNING level log messages.
 *
 *    Syntax:
 *    logger.warning("Invalid login attempt");
 *
 *
 * 4. Using info() method:
 *    -> Used to generate INFO level log messages.
 *
 *    Syntax:
 *    logger.info("Order placed successfully");
 *
 *
 * 5. Using config() method:
 *    -> Used to generate CONFIG level log messages.
 *
 *    Syntax:
 *    logger.config("Database configuration loaded");
 *
 *
 * 6. Using fine() method:
 *    -> Used to generate FINE level log messages.
 *
 *    Syntax:
 *    logger.fine("Method execution started");
 *
 *
 * 7. Using finer() method:
 *    -> Used to generate FINER level log messages.
 *
 *    Syntax:
 *    logger.finer("Detailed execution information");
 *
 *
 * 8. Using finest() method:
 *    -> Used to generate FINEST level log messages.
 *
 *    Syntax:
 *    logger.finest("Detailed debugging information");
 *
 *
 * NOTE:
 * -> log() is a general-purpose method.
 * -> Other methods are convenience methods for specific levels.
 *
 *
 * ============================================================
 *                  DIFFERENT LOGGING LEVELS
 * ============================================================
 *
 * => Logging levels define the severity or importance of
 *    a log message.
 *
 * 1. SEVERE:
 *    -> Highest standard severity level.
 *    -> Used to represent serious errors or failures.
 *    -> Example: Server is not responding.
 *
 * 2. WARNING:
 *    -> Used to represent warning conditions.
 *    -> Indicates a possible problem that may need attention.
 *    -> Example: Multiple invalid login attempts.
 *
 * 3. INFO:
 *    -> Used to display general information about application
 *       execution.
 *    -> Example: Order placed successfully.
 *
 * 4. CONFIG:
 *    -> Used to display static configuration information.
 *    -> Example: Database configuration loaded.
 *
 * 5. FINE:
 *    -> Used to display general debugging information.
 *    -> Example: Method execution started.
 *
 * 6. FINER:
 *    -> Used to display more detailed debugging information.
 *    -> Example: Method parameters and execution details.
 *
 * 7. FINEST:
 *    -> Used to display highly detailed debugging information.
 *    -> Example: Detailed execution flow.
 *
 * 8. OFF:
 *    -> Used to turn off logging.
 *
 * 9. ALL:
 *    -> Used to enable all logging messages.
 *
 *
 * LOGGING SEVERITY ORDER:
 *
 * SEVERE > WARNING > INFO > CONFIG > FINE > FINER > FINEST
 *
 * NOTE:
 * -> Default logging level is INFO.
 * -> OFF and ALL are special control levels.
 *
 *
 * ============================================================
 *                    LOGGING HANDLERS
 * ============================================================
 *
 * => Handlers define where log messages are sent or stored.
 *
 * 1. ConsoleHandler:
 *    -> Displays log messages on the console.
 *
 *    Syntax:
 *    ConsoleHandler handler = new ConsoleHandler();
 *
 *    Example:
 *    logger.addHandler(new ConsoleHandler());
 *
 *
 * 2. FileHandler:
 *    -> Stores log messages in a file.
 *
 *    Syntax:
 *    FileHandler handler = new FileHandler("application.log");
 *
 *    Example:
 *    logger.addHandler(new FileHandler("application.log"));
 *
 *
 * 3. SocketHandler:
 *    -> Sends log messages to a remote server through a socket.
 *
 *    Syntax:
 *    SocketHandler handler = new SocketHandler("localhost", 5000);
 *
 *    Example:
 *    logger.addHandler(new SocketHandler("localhost", 5000));
 *
 *
 * 4. MemoryHandler:
 *    -> Temporarily stores log messages in an in-memory buffer.
 *    -> Sends buffered messages to a target handler when
 *       the specified trigger level is reached.
 *
 *    Syntax:
 *    MemoryHandler handler = new MemoryHandler(
 *            new ConsoleHandler(), 100, Level.SEVERE);
 *
 *    Example:
 *    logger.addHandler(handler);
 *
 *
 * ============================================================
 *                 OTHER IMPORTANT CLASSES
 * ============================================================
 *
 * 1. Logger:
 *    -> Used to generate log messages.
 *    -> getLogger() method is used to obtain a Logger object.
 *
 *    Syntax:
 *    Logger logger = Logger.getLogger("MyLogger");
 *
 *
 * 2. Level:
 *    -> Defines the severity or importance of log messages.
 *
 *    Syntax:
 *    logger.log(Level.SEVERE, "Error message");
 *
 *
 * 3. Handler:
 *    -> Defines the destination of log messages.
 *
 *
 * 4. Formatter:
 *    -> Defines the format in which log messages are displayed
 *       or stored.
 *
 
 * ============================================================
 *                    setLevel() METHOD
 * ============================================================
 *
 * => setLevel() Logger class ka method hai.
 *
 * => Iska use Logger ka logging level set karne ke liye hota hai.
 *
 * => Hum jis level ko set karte hain, us level ke aur usse
 *    higher priority wale log messages hi print hote hain.
 *
 * Example:
 *
 * logger.setLevel(Level.WARNING);
 *
 * -> WARNING set karne par:
 *    SEVERE  -> Print hoga
 *    WARNING -> Print hoga
 *    INFO    -> Print nahi hoga
 *    CONFIG  -> Print nahi hoga
 *    FINE    -> Print nahi hoga
 *    FINER   -> Print nahi hoga
 *    FINEST  -> Print nahi hoga
 *
 * => Kyunki SEVERE aur WARNING ki priority WARNING se
 *    higher ya equal hai.
 *
 *
 * DIFFERENT setLevel() CONFIGURATIONS:
 *
 * 1. logger.setLevel(Level.SEVERE);
 *    -> Sirf SEVERE messages print honge.
 *
 * 2. logger.setLevel(Level.WARNING);
 *    -> SEVERE aur WARNING messages print honge.
 *
 * 3. logger.setLevel(Level.INFO);
 *    -> SEVERE, WARNING aur INFO messages print honge.
 *
 * 4. logger.setLevel(Level.CONFIG);
 *    -> SEVERE se lekar CONFIG tak ke messages print honge.
 *
 * 5. logger.setLevel(Level.FINE);
 *    -> SEVERE se lekar FINE tak ke messages print honge.
 *
 * 6. logger.setLevel(Level.FINER);
 *    -> SEVERE se lekar FINER tak ke messages print honge.
 *
 * 7. logger.setLevel(Level.FINEST);
 *    -> Saare standard logging level ke messages print honge.
 *
 * 8. logger.setLevel(Level.ALL);
 *    -> Saare logging messages allow honge.
 *
 * 9. logger.setLevel(Level.OFF);
 *    -> Koi bhi logging message print nahi hoga.
 *
 * NOTE:
 * -> Logger aur Handler dono ke logging level ka effect
 *    messages print hone par padta hai.
 *
 * ============================================================
 
 */

// This is a normal Java-based program, not a Spring Boot program.

public class P4_PrgmToDisplyLogInFileWithReadableFormatUsgJavaLoggingApiAndSimpleFormatter {

    public static void main(String[] args) throws IOException {

        System.out.println("-----------------Application started----------------");
        
        FileHandler  fileHandler=new FileHandler("D:\\SpringBoot\\Lec13_Logging_Usg__JavaLoggingApi_Log4J_SLF4J_Logback\\P4_PrgmToDisplyLogInFileWithReadableFormatUsgJavaLoggingApiAndSimpleFormatter\\P4_Logging.log");
        
        SimpleFormatter format=new SimpleFormatter();
        fileHandler.setFormatter(format);

        Logger logger = Logger.getLogger(
                P4_PrgmToDisplyLogInFileWithReadableFormatUsgJavaLoggingApiAndSimpleFormatter.class.getName());

        logger.addHandler(fileHandler);
        

        /*
         * Setting Logger Level:
         *
         * Logger ke multiple logging levels hote hain, jaise SEVERE,
         * WARNING, INFO, CONFIG, FINE, FINER aur FINEST.
         *
         * setLevel() method ka use karke hum decide kar sakte hain
         * ki kaunse logging messages print honge.
         *
         * -> Hum jo logging level set karte hain, us level ke aur
         *    usse higher priority wale messages print honge.
         *
         * -> Us level se lower priority wale messages print nahi honge.
         *
         * Example:
         * Agar WARNING set kiya hai, toh SEVERE aur WARNING messages
         * print honge, lekin INFO, CONFIG, FINE etc. print nahi honge.
         */
        logger.setLevel(Level.WARNING);
      

        logger.log(Level.SEVERE, "Server is not responding");

        logger.log(Level.WARNING, "3 Invalid login attempts");

        logger.log(Level.INFO, "Order placed Successfully");

        System.out.println("----------------Application Stopped-------------");

    }

}
