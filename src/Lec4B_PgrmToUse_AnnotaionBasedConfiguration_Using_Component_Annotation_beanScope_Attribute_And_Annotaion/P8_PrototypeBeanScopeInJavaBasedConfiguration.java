package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 
 *============================================================
 * 1. @Scope("prototype") Annotation:
 *============================================================
 *
 * @Scope annotation Bean ka scope define karta hai.
 *
 * Yahan @Scope("prototype") specify kiya hai.
 *
 * Prototype ka meaning hota hai har baar ek naya object.
 *
 * Jab bhi hum same Bean ko getBean() ke through request karte hain,
 * Spring har baar ek naya object create karke return karta hai.
 *
 * Here, every getBean() request creates a separate object.
 *
 * Agar hum same Bean ko three times request karte hain,
 * toh Spring three different objects create karega.
 *
 * Hence, std1, std2 and std3 will refer to different objects.
 *
 * NOTE:
 * By default, Spring Bean ka scope Singleton hota hai.
 * Lekin yahan @Scope("prototype") specify kiya hai,
 * isliye Bean ka scope Prototype hoga.
 *
 *============================================================
 */
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;


@Configuration
public class P8_PrototypeBeanScopeInJavaBasedConfiguration {

	@Bean("studObj1")
	@Scope("prototype")  
	public P5_StudentJavaBeanClass createStdObject() {

        // Object creation and initialization

		P5_StudentJavaBeanClass std = new P5_StudentJavaBeanClass();
		std.setBranch("DS");
		std.setDiv("A");
		std.setId(56);
		std.setName("ayush");
		return std;
	}

}
