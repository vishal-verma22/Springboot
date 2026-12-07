package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/*
 * This is a Java-Based Configuration Class.
 *
 *============================================================
 * 1. @Configuration Annotation:
 *============================================================
 *
 * @Configuration annotation ka use class ko Spring
 * Configuration Class ke roop mein define karne ke liye
 * kiya jata hai.
 *
 *============================================================
 * 2. @ComponentScan Annotation:
 *============================================================
 *
 * @ComponentScan annotation ka use specified package ko
 * scan karne ke liye kiya jata hai.
 *
 * Iske through Spring specified package ke andar
 * @Component annotation wali eligible classes ko detect
 * karke unke Beans automatically create aur register karta hai.
 *
 * Isliye hume har class ke liye separately @Bean annotation
 * ya XML mein <bean> tag define karne ki zarurat nahi hoti.
 *
 *============================================================
 * Multiple Packages ko Scan karne ke 2 Ways:
 *============================================================
 *
 * 1. Single @ComponentScan Annotation:
 *    Comma-separated packages specify kar sakte hain.
 *
 *    @ComponentScan({"com.student", "com.teacher"})
 *
 * 2. Multiple @ComponentScan Annotations:
 *    @ComponentScans ka use kar sakte hain.
 *
 *    @ComponentScans({
 *        @ComponentScan("com.student"),
 *        @ComponentScan("com.teacher")
 *    })
 *
 * Dono ways valid hain.
 *
 *============================================================
 */

@Configuration
@ComponentScan(
    basePackages = "Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion"
)
public class P10_JavaBasedConfigurationUsingComponentScan {

}