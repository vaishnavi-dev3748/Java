package com.java.Experiment2;

import java.util.*;

// Student Class
class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + marks);
    }
}

public class Student{

    public static void main(String[] args) {

        ArrayList<StudentRecord> students = new ArrayList<>();

        students.add(new StudentRecord(101, "Amit", 85.5));
        students.add(new StudentRecord(102, "Riya", 92.0));
        students.add(new StudentRecord(103, "Karan", 78.0));
        students.add(new StudentRecord(104, "Sneha", 88.5));

        System.out.println("Original Records:");
        display(students);

        Collections.sort(students, Comparator.comparing(s -> s.name));

        System.out.println("\nSorted by Name:");
        display(students);

        Collections.sort(students, Comparator.comparingDouble(s -> s.marks));

        System.out.println("\nSorted by Marks:");
        display(students);

        StudentRecord topper = Collections.max(students, Comparator.comparingDouble(s -> s.marks));
        System.out.println("\nTopper: " + topper.name + " - " + topper.marks);

        double total = 0;
        for (StudentRecord s : students) {
            total += s.marks;
        }

        double avg = total / students.size();
        System.out.println("Average Marks: " + avg);
    }

    static void display(ArrayList<StudentRecord> list) {
        for (StudentRecord s : list) {
            s.display();
        }
    }
}