package com.example.listycity6;

/**
 * This is a class that defines a City
 */
public class City implements Comparable {
    //Attributes
    private String city;
    private String province;

    //Constructors
    /**
     * @param city a City Name
     * @param province a Province Name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    //Getters & Setters
    /**
     * @return Returns the 'city' attribute
     */
    String getCityName(){
        return this.city;
    }
    /**
     * @return Returns the 'province' attribute
     */
    String getProvinceName(){
        return this.province;
    }

    //Methods

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

}
