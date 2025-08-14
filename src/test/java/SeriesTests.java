package com.mycompany.progprac;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SeriesTests {
    private Series series;

    @BeforeEach
    public void setup() {
        series = new Series(new Scanner(System.in));
        series.addSeries(new SeriesModel("S001", "Planet Zero", "13", "10"));
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel found = series.findSeries("S001");
        assertNotNull(found);
        assertEquals("Planet Zero", found.SeriesName);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        assertNull(series.findSeries("S999"));
    }

    @Test
    public void TestUpdateSeries() {
        boolean ok = series.updateSeries("S001", "Planet Zero: Redux", "16", "12");
        assertTrue(ok);
        SeriesModel updated = series.findSeries("S001");
        assertEquals("Planet Zero: Redux", updated.SeriesName);
        assertEquals("16", updated.SeriesAge);
        assertEquals("12", updated.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        assertTrue(series.deleteSeries("S001"));
        assertNull(series.findSeries("S001"));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        assertFalse(series.deleteSeries("S999"));
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(Series.isValidAgeRestriction("2"));
        assertTrue(Series.isValidAgeRestriction("18"));
        assertTrue(Series.isValidAgeRestriction("13"));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(Series.isValidAgeRestriction("1"));
        assertFalse(Series.isValidAgeRestriction("19"));
        assertFalse(Series.isValidAgeRestriction("abc"));
        assertFalse(Series.isValidAgeRestriction(""));
    }
}
