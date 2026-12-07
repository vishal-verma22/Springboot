package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/*
 * Write a  program to demonstrate Prototype Bean Scope
 * using Java-Based Configuration and Annotations.
 * This is the Main Application Class.
 *
 * Is program mein hum Java-Based Configuration ka use
 * karke Spring Container create kar rahe hain.
 *
 *============================================================
 * AnnotationConfigApplicationContext:
 *============================================================
 *
 * Iska use Java-Based Configuration Class ke through
 * Spring Container create aur initialize karne ke liye
 * kiya jata hai.
 *
 * Yahan humne P10_JavaBasedConfigurationUsingComponentScan
 * class ko pass kiya hai.
 *
 * Spring @ComponentScan ke through Student class ko scan
 * karke uska Bean automatically register karta hai.
 *
 *============================================================
 * Prototype Bean Scope:
 *============================================================
 *
 * Student class mein @Scope("prototype") define kiya hai.
 *
 * Isliye jab bhi hum getBean() call karenge, Spring har baar
 * ek naya Student object create karke return karega.
 *
 * Hence, std, std2 aur std3 teeno different objects honge.
 *
 *============================================================
 */

public class P10_PrgmToDemstePrototypeUsingJavaBasedConfigurationMainApp {

    public static void main(String[] args) {

       
        AnnotationConfigApplicationContext container =
                new AnnotationConfigApplicationContext(
                        P10_JavaBasedConfigurationUsingComponentScan.class);

       
        P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation std =
                container.getBean(
                        P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation.class);

     
        P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation std2 =
                container.getBean(
                        P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation.class);

      
        P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation std3 =
                container.getBean(
                        P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation.class);

      


    

        std3.display();
        
        System.out.println(std);
        System.out.println(std2);
        System.out.println(std3);


      

      
    }
}