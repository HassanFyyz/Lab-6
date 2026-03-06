package com.example.listycity;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CityListTest {

    private CityList cityList;
    private City lahore;
    private City karachi;
    private City quetta;

    @Before
    public void setUp() {
        cityList = new CityList();
        lahore   = new City("Lahore",  "Punjab");
        karachi  = new City("Karachi", "Sindh");
        quetta   = new City("Quetta",  "Balochistan");

        cityList.add(lahore);
        cityList.add(karachi);
    }

    // hasCity() tests

    @Test
    public void testHasCityReturnsTrueForAddedCity() {
        assertTrue(cityList.hasCity(lahore));
    }

    @Test
    public void testHasCityUsesEqualsNotReference() {
        // Brand new object with same data — proves equals() is used, not ==
        City anotherLahore = new City("Lahore", "Punjab");
        assertTrue(cityList.hasCity(anotherLahore));
    }

    @Test
    public void testHasCityReturnsFalseForAbsentCity() {
        assertFalse(cityList.hasCity(quetta));
    }

    // delete() tests

    @Test
    public void testDeleteActuallyRemovesCityFromList() {
        cityList.delete(lahore);
        assertFalse(cityList.hasCity(lahore));
    }

    @Test
    public void testDeleteReducesCountByOne() {
        int before = cityList.countCities();
        cityList.delete(karachi);
        assertEquals(before - 1, cityList.countCities());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDeleteThrowsExceptionForCityNotInList() {
        cityList.delete(quetta);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDeleteThrowsExceptionOnSecondDelete() {
        cityList.delete(lahore);
        cityList.delete(lahore); // second delete should throw
    }

    // countCities() tests

    @Test
    public void testCountCitiesAfterSetUp() {
        assertEquals(2, cityList.countCities());
    }

    @Test
    public void testCountCitiesOnEmptyList() {
        CityList empty = new CityList();
        assertEquals(0, empty.countCities());
    }

    @Test
    public void testCountCitiesIncreasesAfterAdd() {
        cityList.add(quetta);
        assertEquals(3, cityList.countCities());
    }

    @Test
    public void testCountCitiesDecreasesAfterDelete() {
        cityList.delete(lahore);
        assertEquals(1, cityList.countCities());
    }
}