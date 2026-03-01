package com.chicdion.studentsort;

import java.util.ArrayList;
import java.util.Comparator;

// IMPROVEMENT: Moved sorting logic into a separate class for better structure.
public class SelectionSort {

    public static void sort(ArrayList<Student> students, Comparator<Student> comparator) {
        for (int i = 0; i < students.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < students.size(); j++) {
                if (comparator.compare(students.get(j), students.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            // IMPROVEMENT: Only swap when needed.
            if (minIndex != i) {
                Student temp = students.get(i);
                students.set(i, students.get(minIndex));
                students.set(minIndex, temp);
            }
        }
    }
}