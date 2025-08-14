package com.mycompany.progprac;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public boolean addStudent(Student s) {
        if (s == null) return false;
        if (findById(s.getId()) != null) return false;
        students.add(s);
        return true;
    }

    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean updateMarks(String id, int[] newMarks) {
        Student s = findById(id);
        if (s == null) return false;
        s.setMarks(newMarks);
        return true;
    }

    public String buildReport() {
        if (students.isEmpty()) return "No students captured.\n";

        StringBuilder sb = new StringBuilder();
        sb.append("\n=============== STUDENT MARKS REPORT ===============\n");
        sb.append(String.format("%-10s %-25s %-12s %-10s\n", "ID", "Name", "Average", "Highest"));
        sb.append("----------------------------------------------------\n");
        for (Student s : students) {
            sb.append(String.format("%-10s %-25s %-12.2f %-10d\n",
                    s.getId(), s.getFullName(), s.getAverage(), s.getHighest()));
        }
        sb.append("====================================================\n");
        return sb.toString();
    }

    public List<Student> getAllReadonly() {
        return List.copyOf(students);
    }
}
