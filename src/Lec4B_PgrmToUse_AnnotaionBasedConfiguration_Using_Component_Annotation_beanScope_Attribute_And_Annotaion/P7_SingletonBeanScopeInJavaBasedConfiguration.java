package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*

 *============================================================
 * 1. @Scope("singleton") Annotation:
 *============================================================
 *
 * @Scope annotation Bean ka scope define karta hai.
 *
 * Yahan @Scope("singleton") specify kiya hai.
 *
 * Singleton ka meaning hota hai Single Object (Ek hi Object).
 *
 * Spring Container is Bean ka sirf ek object create karta hai
 * aur jab bhi hum same Bean ko multiple times getBean() ke
 * through request karte hain, Spring wahi same object return karta hai.
 *
 * NOTE:
 * By default, Spring Bean ka scope Singleton hota hai.
 * Agar hum @Scope("singleton") specify nahi bhi karte,
 * tab bhi Bean ka scope Singleton hi hota hai.
 *
 *============================================================
 */
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;


@Configuration
public class P7_SingletonBeanScopeInJavaBasedConfiguration {

	@Bean("studObj1")
	@Scope("singleton")  // by-default its singleton whether we write or not
	public P5_StudentJavaBeanClass createStdObject() {

        // Object creation and initialization

		P5_StudentJavaBeanClass std = new P5_StudentJavaBeanClass();
		std.setBranch("IOT");
		std.setDiv("B");
		std.setId(99);
		std.setName("jonhy");
		return std;
	}

}
