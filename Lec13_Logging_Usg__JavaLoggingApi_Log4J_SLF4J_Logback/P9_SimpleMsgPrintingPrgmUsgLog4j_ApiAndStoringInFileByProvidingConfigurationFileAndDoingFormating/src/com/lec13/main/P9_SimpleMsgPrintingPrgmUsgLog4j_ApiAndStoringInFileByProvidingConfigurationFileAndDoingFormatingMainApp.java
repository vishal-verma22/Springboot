
package com.lec13.main;

/*

============================================================
PS:
Write a Java program to demonstrate the use of Log4j 2 
API & Storing in File by providing Log4j configuration file(configuration.properties)

=>In this program we storing the info in file as well as displaying in console
  If we want that we only store info in file then remove the console configuration 
  from configuration.properties file.
===============================================================

NOTE:
 Log4j version ke according configuration syntax aur supported features 
 vary krte he.
 
=> Log4j 2 mein agar Configuration File provide nahi karte,
   toh Log4j Default Configuration use karta hai.

=> Default Configuration mein ERROR level aur usse higher
   severity ke messages hi console par display hote hain.

=> ERROR level se lower severity ke messages default mein
   display nahi hote.

=> Default Configuration mein:

   FATAL  -> Print hoga
   ERROR  -> Print hoga
   WARN   -> Print nahi hoga
   INFO   -> Print nahi hoga
   DEBUG  -> Print nahi hoga
   TRACE  -> Print nahi hoga

========================================================================================

1. WHAT IS LOG4J 2?

=> Log4j 2 is a logging framework used in Java applications
   to generate and manage log messages.

=> Logging ka use application ke execution ko track karne,
   errors identify karne aur debugging karne ke liye hota hai.

=> Log4j 2 mein hum different logging levels use kar sakte hain.

Example:

   logger.fatal("Server not responding");
   logger.error("Database connection failed");
   logger.warn("Jdbc not working");
   logger.info("Application started");
   logger.debug("Checking application data");
   logger.trace("Entering method");


2. WHAT IS LOG4J CONFIGURATION FILE?

=> Log4j 2 mein Configuration File ka use logging ko
   configure karne ke liye hota hai.

=> Configuration File Log4j ko instructions provide karti hai
   ki logging kaise perform karni hai.

=> Configuration File ki help se hum decide kar sakte hain:

   1. Which logging levels should be displayed?

   2. Where should log messages be displayed?
      (Console or File)

   3. What should be the format of log messages?

   4. Which Appender should be used?

=> Log4j 2 mein hum XML, Properties, JSON aur YAML jaise
   configuration formats use kar sakte hain.


3. IS CONFIGURATION FILE MANDATORY IN LOG4J 2?

=> Nahi, Log4j 2 mein Configuration File dena compulsory
   nahi hai.

=> Jab hum Log4j 2 ka program execute karte hain, toh
   Log4j sabse pehle available configuration file search karta hai.

CASE 1: CONFIGURATION FILE AVAILABLE HAI

   -> Agar log4j2.xml ya log4j2.properties file available hai,
      toh Log4j us file mein di gayi configuration ke according
      logging perform karta hai.

CASE 2: CONFIGURATION FILE AVAILABLE NAHI HAI

   -> Agar Log4j ko koi configuration file nahi milti,
      toh Log4j apni Default Configuration use karta hai.

=> Default Configuration:

   -> Default configuration mein normally ERROR aur usse
      higher severity ke messages console par display hote hain.

   -> Isliye FATAL aur ERROR messages display hote hain.

   -> WARN, INFO, DEBUG aur TRACE messages display nahi hote.

IMPORTANT:

=> Configuration File mandatory nahi hai.

=> Lekin agar humein apne requirement ke according logging
   control karni hai, toh Configuration File provide karna
   useful hota hai.

Example:

   Without Configuration File:
   -> Log4j Default Configuration use karega.

   With Configuration File:
   -> Log4j humari defined configuration use karega.


4. WHY DOES CONFIGURATION WARNING OCCUR?

=> Jab Log4j ko classpath par configuration file nahi milti,
   toh woh default configuration use karta hai.

=> Is situation mein console par warning message display ho
   sakta hai.

Example:

   ERROR StatusLogger No Log4j 2 configuration file found.
   Using default configuration
   (logging only errors to the console)

=> Meaning:

   Log4j ko configuration file nahi mili, isliye woh
   default configuration use kar raha hai.

=> Ye warning program ki compilation error nahi hai.
   Program default configuration ke saath execute ho sakta hai.


5. WHAT ARE LOGGING LEVELS IN LOG4J 2?

=> Log4j 2 different logging levels provide karta hai,
   jo log messages ki severity ya importance represent karte hain.

   1. FATAL:
      -> Critical problem ko represent karta hai.

   2. ERROR:
      -> Application mein error ko represent karta hai.

   3. WARN:
      -> Warning ya potential problem ko represent karta hai.

   4. INFO:
      -> General application information provide karta hai.

   5. DEBUG:
      -> Application debugging ke liye use hota hai.

   6. TRACE:
      -> Detailed execution information provide karta hai.

=> Logging Levels (Highest to Lowest Severity):

   FATAL -> ERROR -> WARN -> INFO -> DEBUG -> TRACE

IMPORTANT:

=> Agar hum kisi particular logging level ko configure
   karte hain, toh us level aur usse higher severity ke
   messages display hote hain.

Example:

   Root level="INFO"

   -> FATAL, ERROR, WARN aur INFO display honge.

   -> DEBUG aur TRACE display nahi honge.

   Root level="TRACE"

   -> Saare six logging levels ke messages allow honge.


6. IMPORTANT COMPONENTS OF LOG4J 2

A. LOGMANAGER:

   -> LogManager ka use Logger object obtain karne ke liye hota hai.

   Example:

      Logger logger = LogManager.getLogger(MyClass.class);

B. LOGGER:

   -> Logger ka use application mein log messages generate
      karne ke liye hota hai.

   Example:

      logger.info("Application Started");

C. CONFIGURATION FILE:

   -> Logging levels, Appenders aur Layouts configure karti hai.

D. APPENDER:

   -> Decide karta hai ki log messages kahan output honge.

   Example:
      Console Appender
      File Appender

E. LAYOUT:

   -> Log messages ka display format decide karta hai.

F. ROOT LOGGER:

   -> Application ke liye default logging level define karta hai.

G. APPENDER REF:

   -> Logger ko configured Appender ke saath connect karta hai.


7. DIFFERENCE BETWEEN LOGGER AND CONFIGURATION FILE

A. LOGGER:

   -> Logger ka use application mein log messages generate
      karne ke liye hota hai.

   Example:

      logger.fatal("Server not responding");
      logger.warn("Jdbc not working");
      logger.info("Please check database");

B. CONFIGURATION FILE:

   -> Configuration File decide karti hai ki kaunse log
      messages display honge, kahan display honge aur
      kis format mein display honge.

   Example:

      log4j2.xml
      log4j2.properties


============================================================
8. CONFIGURATION FILE FORMATS IN LOG4J 2
============================================================

=> Log4j 2 mein logging configuration define karne ke liye
   different file formats support kiye jaate hain.

=> Main Configuration File Formats:

   1. XML Configuration File  -> log4j2.xml

   2. Properties File         -> log4j2.properties

   3. JSON Configuration File -> log4j2.json

   4. YAML Configuration File -> log4j2.yaml

=> In sabhi files ka purpose same hai:

   Logging levels, Appenders aur Layouts configure karna.


============================================================
9. XML CONFIGURATION FILE (log4j2.xml)
============================================================

=> XML file mein tags and attributes ka use karke
   logging configuration define karte hain.

=> File Name: log4j2.xml

=> Eclipse mein create karne ke steps:

   Step 1:
      src folder par Right Click karo.

   Step 2:
      New -> File select karo.

   Step 3:
      File name enter karo: log4j2.xml

   Step 4:
      Finish par click karo.

   Step 5:
      XML configuration code paste karo.

=> IMPORTANT:

   log4j2.xml file runtime classpath ke root par honi chahiye.

   Eclipse mein normally src folder ke andar rakh sakte hain.


10. UNDERSTANDING log4j2.xml CONFIGURATION

A. CONFIGURATION:

   <Configuration status="WARN">

   -> Ye Log4j ki configuration define karta hai.

   -> status="WARN" Log4j ke internal status messages
      ka level control karta hai.


B. APPENDERS:

   <Appenders>

   -> Appenders decide karte hain ki log messages kahan
      output honge.

   -> Example: Console Appender and File Appender.


C. CONSOLE APPENDER:

   <Console name="Console" target="SYSTEM_OUT">

   -> Console Appender log messages ko console par
      display karta hai.

   -> SYSTEM_OUT ka meaning standard output stream hai.


D. PATTERN LAYOUT:

   <PatternLayout
       pattern="%d{HH:mm:ss} %-5level %logger{36} - %msg%n"/>

   -> PatternLayout decide karta hai ki log messages
      kis format mein display honge.

   -> %d{HH:mm:ss}
      Time display karta hai.

   -> %-5level
      Logging level display karta hai.

   -> %logger{36}
      Logger ka name display karta hai.

   -> %msg
      Actual log message display karta hai.

   -> %n
      New line provide karta hai.


E. LOGGERS:

   <Loggers>

   -> Is section mein logging levels configure karte hain.


F. ROOT LOGGER:

   <Root level="trace">

   -> Root Logger application ke liye default logging
      level define karta hai.

   -> Root level="trace" set karne par saare six logging
      levels ke messages allow hote hain.


G. APPENDER REF:

   <AppenderRef ref="Console"/>

   -> Ye Root Logger ko Console Appender ke saath connect
      karta hai.

   -> Isliye log messages console par display hote hain.


11. COMPLETE XML CONFIGURATION

File Name: log4j2.xml

<?xml version="1.0" encoding="UTF-8"?>

<Configuration status="WARN">

    <Appenders>

        <Console name="Console" target="SYSTEM_OUT">

            <PatternLayout
                pattern="%d{HH:mm:ss} %-5level %logger{36} - %msg%n"/>

        </Console>

    </Appenders>

    <Loggers>

        <Root level="trace">

            <AppenderRef ref="Console"/>

        </Root>

    </Loggers>

</Configuration>


============================================================
12. PROPERTIES CONFIGURATION FILE
============================================================

=> Properties file mein key-value pairs ka use karke
   logging configuration define karte hain.

=> XML ki tarah tags use nahi karte.

   Isme properties aur unki values define karte hain.

=> File Name: log4j2.properties

=> Eclipse mein create karne ke steps:

   Step 1:
      src folder par Right Click karo.

   Step 2:
      New -> File select karo.

   Step 3:
      File name enter karo: log4j2.properties

   Step 4:
      Properties configuration code paste karo.

   Step 5:
      Program execute karo.


13. COMPLETE PROPERTIES CONFIGURATION

File Name: log4j2.properties

status = warn

appender.console.type = Console
appender.console.name = Console
appender.console.target = SYSTEM_OUT

appender.console.layout.type = PatternLayout
appender.console.layout.pattern = %d{HH:mm:ss} %-5level %msg%n

rootLogger.level = trace
rootLogger.appenderRef.console.ref = Console


=> Properties file mein:

   -> Appender define karte hain.

   -> Logging level configure karte hain.

   -> Layout define karte hain.

   -> Logger ko Appender ke saath connect karte hain.


14. DIFFERENCE BETWEEN XML AND PROPERTIES FILE

A. XML CONFIGURATION:

   -> Tags and attributes ka use hota hai.

   -> Configuration structured format mein hoti hai.

   -> File extension .xml hota hai.

   -> Example: log4j2.xml


B. PROPERTIES CONFIGURATION:

   -> Key-value pairs ka use hota hai.

   -> Configuration simple property format mein hoti hai.

   -> File extension .properties hota hai.

   -> Example: log4j2.properties


15. HOW DOES LOG4J SELECT CONFIGURATION FILE?

=> Jab application execute hoti hai, toh Log4j available
   configuration files ko runtime classpath par search karta hai.

=> Agar valid configuration file milti hai, toh uske according
   logging perform hoti hai.

=> Agar configuration file nahi milti, toh default
   configuration use hoti hai.

IMPORTANT:

=> Experiment karte time log4j2.xml aur log4j2.properties
   dono ko ek saath classpath root par mat rakho.

=> Ek time par ek configuration file use karo, taaki
   configuration selection mein confusion na ho.


============================================================
16. DIFFERENCE BETWEEN LOG4J-API AND LOG4J-CORE
============================================================

A. LOG4J-API:

   -> Application mein logging code likhne ke liye use hota hai.

   -> Logger aur LogManager jaise classes provide karta hai.

   Example:

      Logger logger = LogManager.getLogger(MyClass.class);

      logger.info("Application Started");


B. LOG4J-CORE:

   -> Ye Log4j 2 ka actual logging implementation provide
      karta hai.

   -> Configuration file read karta hai.

   -> Logging levels check karta hai.

   -> Appenders aur Layouts ke through log messages
      output karta hai.


IMPORTANT:

=> log4j-api application ko logging API provide karta hai.

=> log4j-core actual logging functionality implement karta hai.

=> Dono JAR files basic Log4j 2 setup ke liye required hain.


============================================================
17. COMPLETE EXECUTION FLOW
============================================================

          Java Application
                 |
                 v
          LogManager.getLogger()
                 |
                 v
             Logger Object
                 |
                 v
          Log Messages Generated
                 |
                 v
       Log4j Configuration Search
                 |
          -------------------
          |                 |
          v                 v
   Configuration        Not Found
      Available              |
          |                  v
          v            Default Configuration
   Custom Configuration     Used
          |                  |
          ---------+---------
                   |
                   v
           Logging Level Check
                   |
                   v
                Appender
                   |
                   v
                 Layout
                   |
                   v
             Console / File


============================================================
18. EXPECTED OUTPUT
============================================================

=> Agar Root level="trace" set kiya hai, toh saare six
   logging levels ke messages allow honge.

Example:

   FATAL - Server not responding
   ERROR - Database connection failed
   WARN  - Jdbc not working
   INFO  - Please check database
   DEBUG - Checking application data
   TRACE - Entering method

=> Sirf wahi messages display honge jinke corresponding
   logging methods application mein call kiye gaye hain.


============================================================
19. IMPORTANT POINTS TO REMEMBER
============================================================

=> Log4j 2 mein Configuration File dena compulsory nahi hai.

=> Configuration file nahi milne par Log4j Default
   Configuration use karta hai.

=> Default configuration normally ERROR aur usse higher
   severity ke messages console par display karti hai.

=> Custom logging requirements ke liye Configuration File
   provide kar sakte hain.

=> XML aur Properties dono configuration formats hain.

=> XML mein tags and attributes use hote hain.

=> Properties mein key-value pairs use hote hain.

=> Root Logger default logging level define karta hai.

=> Console Appender messages ko console par display karta hai.

=> PatternLayout messages ka display format define karta hai.

=> AppenderRef Logger ko Appender ke saath connect karta hai.

=> log4j-api aur log4j-core JAR files basic Log4j 2 setup
   ke liye required hain.

============================================================

*/





import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

public class P9_SimpleMsgPrintingPrgmUsgLog4j_ApiAndStoringInFileByProvidingConfigurationFileAndDoingFormatingMainApp {

    public static void main(String[] args) {
    	Configurator.initialize(null, "classpath:com/lec13/resource/configuration.properties");        // Logger object create karna
        Logger logger = LogManager.getLogger(
                P9_SimpleMsgPrintingPrgmUsgLog4j_ApiAndStoringInFileByProvidingConfigurationFileAndDoingFormatingMainApp.class);

        System.out.println("Application started");
        // Different logging levels use karna
        logger.fatal("Server not responding");
        logger.warn("Jdbc not working");
        logger.info("Please check database");

        
        System.out.println("Application stopped");

    }
}
