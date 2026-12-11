package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/* PS:
 * Program to demonstrate the creation of Engine and Car objects
 * and manually providing Engine dependency to Car class
 * using Normal Java without Spring Dependency Injection.
 * ============================================================
 *  Note:
 * Here, Dependency Injection is achieved manually using Normal Java.
 * Spring IoC Container is not used for object creation or injection.
 * 
  ============================================================
 * Disadvantages of Normal Java (Without Spring DI):
 *
 * 1. Object creation manually karna padta hai.
 *
 * 2. Dependency objects ko manually create karke
 *    dependent class ko provide karna padta hai.
 *
 * 3. Agar dependency change karni ho, toh programmer ko
 *    manually code modify karna pad sakta hai.
 *
 * 4. Tight Coupling:
 *    Car class directly Engine class ke object par depend karti hai.
 *    Agar future mein Engine ki implementation change karni ho,
 *    toh Car class ke code mein bhi changes karne pad sakte hain.
 *    Isse dono classes tightly coupled ho jaati hain.
 *
 * 5. Large applications mein multiple objects aur unki
 *    dependencies ko manually manage karna difficult ho jaata hai..
 *
 * 6. Object lifecycle aur dependency management ki
 *    responsibility programmer ko khud handle karni padti hai.
 *
 * Conclusion:
 * In large applications, manual object creation and dependency
 * management becomes difficult. Therefore, Spring Dependency
 * Injection helps to manage object creation and dependencies.
 */

 
public class P1_NormalJavaPrgmWithoutDependencyInjectionMainApp {

	public static void main(String[] args) {

		P1_Engine engine=new P1_Engine("2012","full Power backup",5000);
		P1_Car car=new P1_Car("Thar",856,"black",engine);
		car.display();
			
			
		

		
	}

}
