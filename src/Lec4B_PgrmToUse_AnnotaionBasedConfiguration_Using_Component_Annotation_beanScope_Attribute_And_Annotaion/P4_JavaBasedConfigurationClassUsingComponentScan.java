package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

/*
 * Yeh ek Java-Based Configuration Class hai.
 *
 * Is class ka use XML Configuration file ki jagah Java
 * Annotations ke through Spring Container ko configure karne
 * ke liye kiya jata hai.
 *
 * @Configuration:
 *    @Configuration annotation batata hai ki yeh class
 *    Spring Container ke liye Configuration Class hai.
 *
 * @ComponentScan:
 *    @ComponentScan annotation ka use Spring ko yeh batane
 *    ke liye hota hai ki kis package ko scan karna hai.
 *
 *    Spring specified package ko scan karta hai aur uske andar
 *    @Component annotation wali classes ko detect karta hai.
 *
 *    Un classes ke Beans automatically create aur register
 *    karta hai Spring Container mein.
 *
 *    Yahan humne @ComponentScan mein package ka naam diya hai,
 *    isliye Spring us package aur uske subpackages ko scan karega.
 *
 * Is approach mein hume XML Configuration file banane ki
 * zarurat nahi hoti aur na hi har Bean ko separately define
 * karna padta hai.
 */

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
// All the three way are valid  any one can we used
//@ComponentScan({"com.student", "com.teacher"})
//@ComponentScan(basePackages = {"com.student", "com.teacher"})--> recommended if having more package
@ComponentScan("Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion")
public class P4_JavaBasedConfigurationClassUsingComponentScan {

}
