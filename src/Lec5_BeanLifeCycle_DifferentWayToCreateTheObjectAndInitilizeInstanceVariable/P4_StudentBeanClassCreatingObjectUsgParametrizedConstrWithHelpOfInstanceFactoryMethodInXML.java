
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

public class P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML {

    // Instance Variables
    int id;
    String name;
    String gender;
    String state;
    int mobileNo;


    /*
     * Parameterized Constructor
     *
     * -> Constructor accepts parameters.
     * -> It initializes the id variable with the given value.
     */

    P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML(int id) {

        System.out.println("Parameterized Constructor invoked");

        this.id = id;
    }


    // Setter Methods - Used to set instance variable values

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


    /*
     * Static Factory Method
     *
     * -> It is a static method that creates and returns an object.
     * -> It calls the Parameterized Constructor.
     * -> Spring Container calls this method using XML configuration.
     */

    public static P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML stdnoOjectCreatn() {

        P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML obj =
                new P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML(10);

        return obj;
    }

}
