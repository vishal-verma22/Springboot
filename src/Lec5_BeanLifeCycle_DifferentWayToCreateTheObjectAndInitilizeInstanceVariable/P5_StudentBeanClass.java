
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * Student Bean Class
 *
 * -> Contains instance variables to store Student details.
 * -> Setter Methods are used to assign values to instance variables.
 * -> Spring Container calls these Setter Methods using XML Property Tags.
 */

// Instance Variables
public class P5_StudentBeanClass {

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
}
