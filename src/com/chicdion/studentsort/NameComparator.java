package com.chicdion.studentsort;

import java.util.Comparator;

public class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        // Ignore case so "alex" and "Alex" sort together
        return a.getName().compareToIgnoreCase(b.getName());
    }
}