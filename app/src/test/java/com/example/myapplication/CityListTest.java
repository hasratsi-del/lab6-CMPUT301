package com.example.myapplication;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import org.junit.Rule;
import org.junit.rules.ExpectedException;

public class CityListTest {
    private CityList cityList;
    private City cityEdmonton;
    private City cityRegina;
    private City cityYellowknife;

    @Before
    public void setUp() {
        cityList = new CityList();
        cityEdmonton = new City("Edmonton", "Alberta");
        cityRegina = new City("Regina", "Saskatchewan");
        cityYellowknife = new City("Yellowknife", "Northwest Territories");
    }

    @Test
    public void testAdd() {
        cityList.add(cityEdmonton);
        assertEquals(1, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(cityEdmonton));

        cityList.add(cityRegina);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(cityRegina));
    }

    @Test
    public void testAddException() {
        cityList.add(cityEdmonton);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(cityEdmonton);
        });
    }

    @Test
    public void testGetCities() {
        cityList.add(cityRegina);
        cityList.add(cityEdmonton);

        // Cities should be sorted by name (Edmonton comes before Regina)
        assertEquals(cityEdmonton, cityList.getCities().get(0));
        assertEquals(cityRegina, cityList.getCities().get(1));
    }

    @Test
    public void testHasCity() {
        assertFalse(cityList.hasCity(cityEdmonton));
        cityList.add(cityEdmonton);
        assertTrue(cityList.hasCity(cityEdmonton));
        assertFalse(cityList.hasCity(cityRegina));
    }

    @Test
    public void testDelete() {
        cityList.add(cityEdmonton);
        cityList.add(cityRegina);
        assertEquals(2, cityList.countCities());

        cityList.delete(cityEdmonton);

        assertEquals(1, cityList.countCities());
        assertFalse(cityList.hasCity(cityEdmonton));
        assertTrue(cityList.hasCity(cityRegina));
    }

    @Test
    public void testDeleteThrowsException() {
        cityList.add(cityEdmonton);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(cityRegina);
        });

        assertTrue(cityList.hasCity(cityEdmonton));
        assertEquals(1, cityList.countCities());
    }

    @Test
    public void testCountCities() {
        assertEquals(0, cityList.countCities());

        cityList.add(cityEdmonton);
        assertEquals(1, cityList.countCities());

        cityList.add(cityRegina);
        assertEquals(2, cityList.countCities());

        cityList.add(cityYellowknife);
        assertEquals(3, cityList.countCities());

        cityList.delete(cityRegina);
        assertEquals(2, cityList.countCities());
    }

    @Test
    public void testAllMethodsTogether() {
        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(cityEdmonton));

        cityList.add(cityEdmonton);
        assertEquals(1, cityList.countCities());
        assertTrue(cityList.hasCity(cityEdmonton));

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(cityRegina);
        });

        assertEquals(1, cityList.countCities());

        cityList.delete(cityEdmonton);
        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(cityEdmonton));
    }
}