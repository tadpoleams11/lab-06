package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that maintains a listy of City objects!!!
 * it provides methods to add, delete, count cities,
 * and to check if a city exists in the listy :)
 * @author Terrence Adams
 * @version 1.0
 * @see City
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * this is a method that adds a city to the listy if it doesn't already exist
     * @param city The city to add
     * @throws IllegalArgumentException if the city is already in the listy
     */
    public void add(City city){
        if(cities.contains(city)){
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * this is a method that checks if a city exists in the list
     * @param city The city to check for in the listy
     * @return true if the city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * this is a method that removes a city from the list if it exists
     * @param city The city to delete from the listy
     * @throws IllegalArgumentException if the city is not in the listy
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in the list");
        }
        cities.remove(city);
    }

    /**
     * this is a method that returns the number of cities in the listy
     * @return The number of cities in the listy
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * this is a method that returns a sorted listy of cities!!
     * @return A sorted List of City objects
     */
    public List<City> getCities(){
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
}
