package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

public class P4_InstanceFactoryMethodCallingClass {

    /*
     * Instance Factory Method
     *
     * -> It is a non-static method.
     * -> It creates an object by calling the Parameterized Constructor.
     * -> It returns the created object to the Spring Container.
     */

    public P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML stdObjectCreatn() {

        // Creating Student Bean object using Parameterized Constructor
        P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML obj =
                new P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML(20);

        // Returning the created object
        return obj;
    }
}