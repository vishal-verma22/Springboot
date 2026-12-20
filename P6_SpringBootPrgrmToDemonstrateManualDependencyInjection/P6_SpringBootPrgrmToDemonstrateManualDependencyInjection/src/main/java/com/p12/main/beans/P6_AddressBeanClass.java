package com.p12.main.beans;

public class P6_AddressBeanClass {

    private String city;
    private String state;
    private String country;
    private int pincode;

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    public void displayAddress() {
        System.out.println("Address Details");
        System.out.println("City    : " + city);
        System.out.println("State   : " + state);
        System.out.println("Country : " + country);
        System.out.println("Pincode : " + pincode);
    }
    
    @Override
    public String toString() {
        return "Address [city=" + city
                + ", state=" + state
                + ", country=" + country
                + ", pincode=" + pincode + "]";
    }
}