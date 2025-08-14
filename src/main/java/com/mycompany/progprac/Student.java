package com.mycompany.progprac;

import java.util.Arrays;

public class Student extends Person {
    private int[] marks;

    public Student(String id, String fullName, int[] marks) {
        super(id, fullName);
        this.marks = marks == null ? new int[0] : Arrays.copyOf(marks, marks.length);
    }

    public int[] getMarks() {
        return Arrays.copyOf(marks, marks.length);
    }

    public void setMarks(int[] marks) {
        this.marks = (marks == null) ? new int[0] : Arrays.copyOf(marks, marks.length);
    }

    public double getAverage() {
        if (marks.length == 0) return 0;
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / (double) marks.length;
    }

    public int getHighest() {
        if (marks.length == 0) return 0;
        int hi = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > hi) hi = marks[i];
        }
        return hi;
    }
}

