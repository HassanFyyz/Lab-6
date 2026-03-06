package com.example.listycity;

import org.junit.Test;
import static org.junit.Assert.*;

public class CityTest {

    @Test
    public void testEqualsReturnsTrueForSameValues() {
        City c1 = new City("Lahore", "Punjab");
        City c2 = new City("Lahore", "Punjab");
        assertEquals(c1, c2);
    }

    @Test
    public void testEqualsReturnsFalseForDifferentName() {
        City c1 = new City("Lahore", "Punjab");
        City c2 = new City("Multan", "Punjab");
        assertNotEquals(c1, c2);
    }

    @Test
    public void testEqualsReturnsFalseForDifferentProvince() {
        City c1 = new City("Lahore", "Punjab");
        City c2 = new City("Lahore", "Sindh");
        assertNotEquals(c1, c2);
    }

    @Test
    public void testEqualsReturnsFalseForNull() {
        City c1 = new City("Lahore", "Punjab");
        assertNotEquals(null, c1);
    }

    @Test
    public void testEqualsReturnsTrueForSameReference() {
        City c1 = new City("Lahore", "Punjab");
        assertEquals(c1, c1);
    }

    @Test
    public void testHashCodeIsEqualForEqualCities() {
        City c1 = new City("Lahore", "Punjab");
        City c2 = new City("Lahore", "Punjab");
        assertEquals(c1.hashCode(), c2.hashCode());
    }
}