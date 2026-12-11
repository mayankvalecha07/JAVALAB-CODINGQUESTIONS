package JavaLabPlan;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.DoubleSummaryStatistics;
import java.util.stream.Collectors;

class Learner {
    int id;
    String name;
    String department;
    double marks;

    Learner(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + department + ", " + marks + ")";
    }
}

public class p19 {
    public static void main(String[] args) {
        List<Learner> students = Arrays.asList(
                new Learner(1, "Aman", "CSE", 85),
                new Learner(2, "Riya", "AI", 92),
                new Learner(3, "Karan", "CSE", 48),
                new Learner(4, "Neha", "AI", 76),
                new Learner(5, "Kabir", "ECE", 61),
                new Learner(6, "Meera", "ECE", 39)
        );

        List<Learner> studentList = students.stream()
                .collect(Collectors.toList());

        Set<String> names = students.stream()
                .map(student -> student.name)
                .collect(Collectors.toSet());

        String allNames = students.stream()
                .map(student -> student.name)
                .collect(Collectors.joining(", "));

        Map<String, List<Learner>> departmentGroups = students.stream()
                .collect(Collectors.groupingBy(student -> student.department));

        Map<Boolean, List<Learner>> passAndFail = students.stream()
                .collect(Collectors.partitioningBy(student -> student.marks >= 40));

        Map<String, Long> departmentCounts = students.stream()
                .collect(Collectors.groupingBy(
                        student -> student.department,
                        Collectors.counting()
                ));

        DoubleSummaryStatistics marksSummary = students.stream()
                .collect(Collectors.summarizingDouble(student -> student.marks));

        System.out.println("Student list: " + studentList);
        System.out.println("Unique names: " + names);
        System.out.println("All names: " + allNames);
        System.out.println("Students by department: " + departmentGroups);
        System.out.println("Passed students: " + passAndFail.get(true));
        System.out.println("Failed students: " + passAndFail.get(false));
        System.out.println("Student count by department: " + departmentCounts);
        System.out.println("Total students: " + marksSummary.getCount());
        System.out.println("Average marks: " + marksSummary.getAverage());
        System.out.println("Minimum marks: " + marksSummary.getMin());
        System.out.println("Maximum marks: " + marksSummary.getMax());
    }
}
