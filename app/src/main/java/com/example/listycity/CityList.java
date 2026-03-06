package com.example.listycity;

import java.util.ArrayList;

/**
 * Represents a managed list of {@link City} objects.
 *
 * <p>This class wraps an {@link ArrayList} and provides domain-specific
 * operations for querying and modifying the collection of cities, including
 * membership checks, deletion with exception handling, and counting.</p>
 *
 * @author Student
 * @version 1.0
 */
public class CityList {

    /** The internal list storing all cities. */
    private ArrayList<City> cities;

    /**
     * Constructs an empty {@code CityList}.
     */
    public CityList() {
        cities = new ArrayList<>();
    }

    /**
     * Adds a city to this list.
     *
     * @param city the {@link City} to add; must not be {@code null}
     */
    public void add(City city) {
        cities.add(city);
    }

    /**
     * Returns whether the specified city belongs to this list.
     *
     * <p>Membership is determined using {@link City#equals(Object)}, which
     * compares cities by name and province. Two distinct {@code City} objects
     * with identical name and province are therefore treated as the same city.</p>
     *
     * @param city the {@link City} to search for; must not be {@code null}
     * @return {@code true} if the list contains a city equal to the given city;
     *         {@code false} otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the specified city from this list.
     *
     * <p>The city is located using {@link City#equals(Object)}, so an equal
     * city (same name and province) does not need to be the exact same object.
     * If the city is <em>not</em> present in the list, an
     * {@link IllegalArgumentException} is thrown.</p>
     *
     * @param city the {@link City} to remove; must not be {@code null}
     * @throws IllegalArgumentException if the city does not exist in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException(
                    "City not found in list: " + city
            );
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in this list.
     *
     * @return the total count of cities; always &ge; 0
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Returns the internal list of cities.
     *
     * <p>Provided for adapter binding and testing purposes.</p>
     *
     * @return the {@link ArrayList} of {@link City} objects
     */
    public ArrayList<City> getCities() {
        return cities;
    }
}