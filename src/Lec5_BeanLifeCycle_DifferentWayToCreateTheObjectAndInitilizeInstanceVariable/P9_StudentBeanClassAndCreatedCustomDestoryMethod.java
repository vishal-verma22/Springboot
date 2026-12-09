
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * Custom Initialization Method
 *
 * -> Programmer khud ye method create karta hai.
 * -> Is method mein instance variables ko initialize kar sakte hain.
 * -> Spring Container XML ke init-method attribute ki help se
 *    automatically is method ko call karta hai.
 * -> Ye method Property Population complete hone ke baad execute hota hai.
 * 
===================================================================================
 * Custom Destruction Method
 *
 * -> Programmer khud ye method create karta hai.
 * -> XML ke destroy-method attribute mein iska method name provide karte hain.
 * -> Spring Container close hone par automatically is method ko call karta hai.
 * -> Is method mein cleanup logic execute kar sakte hain.
 */

// Instance Variables
public class P9_StudentBeanClassAndCreatedCustomDestoryMethod {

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

    // custom init method
    public void initilizingStudnObjInstanceVrb() {
    	id=06;
    	name="Anshika Lot";
    	gender="female";
    	state="maharashtra";
    	mobileNo=578465213;
    	
    	
    }
    
    // Custom Destruction Method
    public void destoryingStudnObj() {
    	System.out.println("Custom destory method invoked");
    	id=' ';
    	name=" ";
    	gender="";
    	state="";
    	mobileNo=' ';
    	
    	
    }
    // Display Method
    public void display() {


        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("State: " + state);
        System.out.println("Mobile No: " + mobileNo);
    }
}
