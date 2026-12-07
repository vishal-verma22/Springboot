package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/*
 * This is a Java Bean class representing Student details.
 *
 * It contains four properties:
 * 1. name
 * 2. branch
 * 3. id
 * 4. div
 *
 *============================================================
 * 1. @Component Annotation:
 *============================================================
 *
 * @Component annotation ka use class ko Spring-managed Bean
 * ke roop mein register karne ke liye kiya jata hai.
 *
 * Spring Component Scanning ke through is class ko identify
 * karke iska Bean automatically create aur register karta hai.
 *
 *============================================================
 * 2. @Scope("prototype") Annotation:
 *============================================================
 *
 * @Scope annotation ka use Bean ka scope define karne ke liye
 * kiya jata hai.
 *
 * Yahan humne @Scope("prototype") specify kiya hai.
 *
 * Prototype Scope mein jab bhi hum same Bean ko getBean()
 * ke through request karte hain, Spring har baar ek naya
 * object create karke return karta hai.
 *
 * Hence, multiple getBean() requests par different objects
 * return hote hain.
 *
 *============================================================
 * 3. @Value Annotation:
 *============================================================
 *
 * @Value annotation ka use Bean ki properties mein values
 * inject karne ke liye kiya jata hai.
 *
 * Yahan humne @Value annotation ko setter methods par use
 * kiya hai.
 *
 * @Value annotation setter method ke parameter mein value
 * inject karta hai aur setter method us value ko instance
 * variable mein assign karta hai.
 *
 *============================================================
 */

@Component
@Scope("prototype")
public class P10_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotation {

    private String name;
    private String branch;
    private int id;
    private String div;

    //============================================================
    // Setter Methods with @Value Annotation
    //============================================================

    @Value("manisha")
    public void setName(String name) {
        this.name = name;
    }

    @Value("BAF")
    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Value("112")
    public void setId(int id) {
        this.id = id;
    }

    @Value("A")
    public void setDiv(String div) {
        this.div = div;
    }

    //============================================================
    // Getter Methods
    //============================================================

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getId() {
        return id;
    }

    public String getDiv() {
        return div;
    }

  
    public void display() {
        System.out.println("Name   : " + name);
        System.out.println("Branch : " + branch);
        System.out.println("ID     : " + id);
        System.out.println("Div    : " + div);
    }
}