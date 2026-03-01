package com.chicdion.studentsort;

import java.util.ArrayList;

// IMPROVEMENT: Refactored main program into helper methods for readability.
public class Main {

    public static void main(String[] args) {
        ArrayList<Student> students = createStudents();

        System.out.println("Original List:");
        displayStudents(students);

        // IMPROVEMENT: Sort by name using separate comparator class.
        SelectionSort.sort(students, new NameComparator());
        System.out.println("\nSorted by Name:");
        displayStudents(students);

        // IMPROVEMENT: Re-create original list before second sort
        // so that each sort starts fresh and is easier to follow.
        students = createStudents();

        // IMPROVEMENT: Sort by roll number using separate comparator class.
        SelectionSort.sort(students, new RollNoComparator());
        System.out.println("\nSorted by Roll Number:");
        displayStudents(students);
    }

    public static ArrayList<Student> createStudents() {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(104, "Chic", "Colorado Springs"));
        students.add(new Student(101, "Brittani", "Denver"));
        students.add(new Student(110, "Leilani", "Pueblo"));
        students.add(new Student(103, "Braxton", "Monument"));
        students.add(new Student(107, "Ava", "Castle Rock"));
        students.add(new Student(102, "Noah", "Fountain"));
        students.add(new Student(109, "Emma", "Peyton"));
        students.add(new Student(105, "Liam", "Security"));
        students.add(new Student(108, "Sophia", "Manitou Springs"));
        students.add(new Student(106, "Mason", "Falcon"));

        return students;
    }

    public static void displayStudents(ArrayList<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}