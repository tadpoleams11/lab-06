package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a city by its name and province.
 * It implements Comparable to allow sorting by city name.
 */
public class City implements Comparable<City>{
    private String city;
    private String province;

    /**
     * Constructs a City with a name and a province.
     * @param city The name of the city.
     * @param province The name of the province.
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     * @return The city name.
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province.
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city based on their names.
     * @param o The other city to compare to.
     * @return A negative integer, zero, or a positive integer as this city's name
     *         is lexicographically less than, equal to, or greater than the specified city's name.
     */
    @Override
    public int compareTo(City o){
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Checks if this city is equal to another object.
     * Two cities are considered equal if they have the same name and province.
     * @param o The object to compare with.
     * @return true if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city) && Objects.equals(province, city1.province);
    }

    /**
     * Returns a hash code for this city based on its name and province.
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
