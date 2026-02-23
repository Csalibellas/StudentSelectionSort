package com.chicdion.studentsort;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Test case 1: normal set of 10 students
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(104, "Chic", "Colorado Springs"));
        students.add(new Student(101, "Brittani", "Colorado Springs"));
        students.add(new Student(109, "Leilani", "Colorado Springs"));
        students.add(new Student(102, "Braxton", "Colorado Springs"));
        students.add(new Student(108, "Dion", "Colorado Springs"));
        students.add(new Student(105, "Alex", "Denver"));
        students.add(new Student(107, "Zoe", "Pueblo"));
        students.add(new Student(110, "Mia", "Aurora"));
        students.add(new Student(103, "Noah", "Boulder"));
        students.add(new Student(106, "Ethan", "Fort Collins"));

        System.out.println("=== ORIGINAL LIST ===");
        printList(students);

        // Sort by name
        SelectionSort.sort(students, new NameComparator());
        System.out.println("\n=== SORTED BY NAME ===");
        printList(students);

        // Sort by roll number
        SelectionSort.sort(students, new RollnoComparator());
        System.out.println("\n=== SORTED BY ROLL NUMBER ===");
        printList(students);

        // Test case 2: names with different casing + duplicate names
        ArrayList<Student> test2 = new ArrayList<>();
        test2.add(new Student(3, "alex", "A"));
        test2.add(new Student(2, "Alex", "B"));
        test2.add(new Student(1, "ALEx", "C"));
        test2.add(new Student(5, "brian", "D"));
        test2.add(new Student(4, "Brian", "E"));
        test2.add(new Student(10, "zoe", "F"));
        test2.add(new Student(9, "Zoe", "G"));
        test2.add(new Student(8, "mia", "H"));
        test2.add(new Student(7, "Mia", "I"));
        test2.add(new Student(6, "Noah", "J"));

        System.out.println("\n\n=== TEST CASE 2: ORIGINAL ===");
        printList(test2);

        SelectionSort.sort(test2, new NameComparator());
        System.out.println("\n=== TEST CASE 2: SORTED BY NAME (IGNORE CASE) ===");
        printList(test2);

        SelectionSort.sort(test2, new RollnoComparator());
        System.out.println("\n=== TEST CASE 2: SORTED BY ROLL NUMBER ===");
        printList(test2);
    }

    private static void printList(ArrayList<Student> list) {
        for (Student s : list) {
            System.out.println(s);
        }
    }
}