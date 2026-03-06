package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city with a name and province.
 *
 * <p>This class models a city entity used within the {@link CityList} collection.
 * Two cities are considered equal if they share the same name and province.</p>
 *
 * @author Student
 * @version 1.0
 */
public class City {

    /** The name of the city. */
    private String name;

    /** The province the city belongs to. */
    private String province;

    /**
     * Constructs a new {@code City} with the specified name and province.
     *
     * @param name     the name of the city; must not be {@code null}
     * @param province the province the city belongs to; must not be {@code null}
     */
    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    /**
     * Returns the name of this city.
     *
     * @return the city name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the province this city belongs to.
     *
     * @return the province name
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the name of this city.
     *
     * @param name the new city name; must not be {@code null}
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the province of this city.
     *
     * @param province the new province name; must not be {@code null}
     */
    public void setProvince(String province) {
        this.province = province;
    }

    /**
     * Indicates whether some other object is "equal to" this city.
     *
     * <p>Two {@code City} objects are considered equal if they have the same
     * name and province (both case-sensitive). This allows {@link CityList}
     * methods such as {@code hasCity()} and {@code delete()} to find cities
     * by value rather than by reference.</p>
     *
     * @param o the object to compare with this city
     * @return {@code true} if the given object is a {@code City} with the same
     *         name and province; {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return Objects.equals(name, city.name) &&
                Objects.equals(province, city.province);
    }

    /**
     * Returns a hash code value for this city.
     *
     * <p>Consistent with {@link #equals(Object)}: cities that are equal will
     * always return the same hash code.</p>
     *
     * @return a hash code value for this city
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, province);
    }

    /**
     * Returns a human-readable string representation of this city,
     * formatted for display in a list view.
     *
     * @return a string in the format {@code "CityName    Province"}
     */
    @Override
    public String toString() {
        return name + "    " + province;
    }
}