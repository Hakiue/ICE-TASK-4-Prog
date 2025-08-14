package com.mycompany.progprac;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentManagerTests {
    private StudentManager mgr;

    @BeforeEach
    public void setup() {
        mgr = new StudentManager();
        mgr.addStudent(new Student("ST01", "Anele Adams", new int[]{60, 70, 80}));
    }

    @Test
    public void testAddAndSearchStudent() {
        Student found = mgr.findById("ST01");
        assertNotNull(found);
        assertEquals("Anele Adams", found.getFullName());
    }

    @Test
    public void testAverageAndHighest() {
        Student s = mgr.findById("ST01");
        assertEquals(70.0, s.getAverage(), 0.0001);
        assertEquals(80, s.getHighest());
    }

    @Test
    public void testUpdateMarks() {
        boolean ok = mgr.updateMarks("ST01", new int[]{90, 90});
        assertTrue(ok);
        Student s = mgr.findById("ST01");
        assertEquals(90.0, s.getAverage(), 0.0001);
        assertEquals(90, s.getHighest());
    }

    @Test
    public void testDuplicateIdNotAllowed() {
        assertFalse(mgr.addStudent(new Student("ST01", "Duplicate", new int[]{50})));
    }
}
