package Lec8_P_And_C_Namespace_In_Spring_XML_Configuration;

/*
 * PS:
 * Program to demonstrate the configuration of Student Bean properties
 * using index-based constructor arguments with C Namespace in
 * Spring XML configuration.
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_PrgrmToConfigureBeanPropertiesUsingCNamespaceWithIndexMainApp {

    public static void main(String args[]) {

        ApplicationContext container = new ClassPathXmlApplicationContext(
                "Lec8_P_And_C_Namespace_In_Spring_XML_Configuration/P5_StudentCNamespaceWithIndexBasedConfiguratnFile.xml");

        P4_StudentInfoBeanclass  stdObj = container.getBean(
                "studentObj", P4_StudentInfoBeanclass .class);

        stdObj.displayStudentInfo();
    }
}
