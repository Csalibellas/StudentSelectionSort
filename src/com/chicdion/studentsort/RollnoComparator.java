package com.chicdion.studentsort;

import java.util.Comparator;

// IMPROVEMENT: a Separate comparator class used to sort by roll number.
public class RollNoComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.getRollno(), s2.getRollno());
    }
}