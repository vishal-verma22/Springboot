
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

import javax.annotation.PostConstruct;
/*
 * @PostConstruct Annotation
 *
 * -> @PostConstruct is used to define a Bean Initialization Method.
 *
 * -> Is annotation ko initialization method ke upar lagate hain.
 *
 * -> Spring Container automatically is annotation wale method ko call karta hai.
 *
 * -> Ye method Property Population complete hone ke baad execute hota hai.
 *
 * -> Is method mein hum instance variables ko initialize ya modify kar sakte hain.
 *
 * -> Is method ko use karne ke liye Spring 5.3.x mein
 *    javax.annotation-api JAR required hai.
 *
 * -> Method ka name hum apni choice ke according rakh sakte hain.
 */


// Instance Variables
public class P8_StudentBeanClassAndCreatedPostConstructAnnotation{

    // Instance Variables
    int id;
    String name;
    String gender;
    String state;
    int mobileNo;

    
    /*
     * Setter Methods
     *
     * -> Used to set values to instance variables.
     * -> Spring Container internally calls these methods
     *    according to the Property Tags defined in XML.
     */

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setMobileNo(int mobileNo) {
        this.mobileNo = mobileNo;
    }

   
    // Display Method
    public void display() {


        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("State: " + state);
        System.out.println("Mobile No: " + mobileNo);
    }

   
    @PostConstruct
	public void InitilizingStudObj()  {
	 	id=06;
    	name="Ansh Lot";
    	gender="male";
    	state="ghansoli";
    	mobileNo=00035;
    			
	}
}
