package com.chicdion.studentsort;

import java.util.Comparator;

// IMPROVEMENTS: a Separate comparator class used to sort by name.
public class NameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}