
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

// Java-based Configuration Class

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * NOTE:
 *
 * 1. Yahan @Configuration annotation ka use karke Java-based
 *    Configuration class create ki hai.
 *
 * 2. @Bean annotation ka use karke humne Student aur Address ke
 *    Beans create kiye hain.
 *
 * 3. Yahan Student ke liye ek Bean (studObj1) aur same Address type
 *    ke do Beans (addressObj1 aur addressObj2) create kiye hain.
 *
 * 4. First Address Bean:
 *    Bean Name : addressObj1
 *    City      : Bhandup
 *    Pincode   : 5652
 *    House No  : 0325
 *
 * 5. Second Address Bean:
 *    Bean Name : addressObj2
 *    City      : Nahur
 *    Pincode   : 32
 *    House No  : 4200
 *
 * 6. Dono Address Beans ka data type same hai, isliye jab Student class
 *    mein @Autowired ke through Address dependency inject hoti hai,
 *    toh Spring ko dono matching Beans milte hain.
 *
 * 7. Is wajah se Spring decide nahi kar pata ki kaunsa Address Bean
 *    inject karna hai aur NoUniqueBeanDefinitionException throw karta hai.
 *
 * 8. Is ambiguity ko resolve karne ke liye Student class ke setAddress()
 *    setter method par @Qualifier("addressObj2") use kiya hai.
 *
 * 9. Isse Spring specifically addressObj2 Bean select karta hai
 *    aur Student object mein Nahur wala Address inject karta hai.
 */

@Configuration
public class P9_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdWithMultipleBeansAmbiguity {

    @Bean("studObj1")
    public P9_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethodWithMultipleBeansAmbiguity creatingStudObj1() {

        P9_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethodWithMultipleBeansAmbiguity stud1 =
                new P9_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethodWithMultipleBeansAmbiguity();

        stud1.setName("khushi");
        stud1.setRollNo(6);

        // Manual DI nahi kar rahe hain; @Autowired se dependency inject hogi.

        return stud1;
    }

    // First Address Bean

    @Bean("addressObj1")
    public P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection creatingAddressObj1() {

        P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection add1 =
                new P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection();

        add1.setPincode(5652);
        add1.setHouseNo(0325);
        add1.setCity("Bhandup");

        return add1;
    }

    // Second Address Bean

    @Bean("addressObj2")
    public P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection creatingAddressObj2() {

        P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection add1 =
                new P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection();

        add1.setPincode(32);
        add1.setHouseNo(4200);
        add1.setCity("nahur");

        return add1;
    }
}
