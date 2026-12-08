
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

public class P2_StudentBeanClassCreatingObjectUsgNoArgumentConstructor {

    // Instance Variables
    int id;
    String name;
    String gender;
    String state;
    int mobileNo;

    /*
     * Default Constructor created by java
       P1_StudentBeanClassCreatingObjectWithByDefaultConstructor(){
     
        }
     
     * Agar hum class me koi constructor define nahi karte,
     * toh Java automatically default constructor provide karta hai.
     *
     * Spring Container object create karte time
     * is default constructor ko invoke karta hai.
     */

    
    // Setter Methods - Used to initialize instance variables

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

        System.out.println("Default Constructor invoked");

        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("State: " + state);
        System.out.println("Mobile No: " + mobileNo);
    }
}
