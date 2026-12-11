package JavaLabPlan;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

class Box<T> {
    private T value;

    void store(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

class FileStudent {
    int id;
    String name;
    double marks;

    FileStudent(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + marks;
    }
}

public class p20 {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.store("Java");
        System.out.println("String stored in box: " + stringBox.get());

        Box<Integer> integerBox = new Box<>();
        integerBox.store(100);
        System.out.println("Integer stored in box: " + integerBox.get());

        Box<FileStudent> studentBox = new Box<>();
        studentBox.store(new FileStudent(1, "Aman", 88.5));
        System.out.println("Student stored in box: " + studentBox.get());

        Path inputFile = Paths.get("students.csv");
        Path outputFile = Paths.get("updated_students.csv");
        List<FileStudent> students = new ArrayList<>();

        try {
            if (!Files.exists(inputFile)) {
                List<String> sampleData = new ArrayList<>();
                sampleData.add("1,Aman,88.5");
                sampleData.add("2,Riya,92.0");
                sampleData.add("3,Karan,76.5");
                Files.write(inputFile, sampleData);
            }

            try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
                String line;

                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");

                    if (values.length != 3) {
                        System.out.println("Skipping invalid row: " + line);
                        continue;
                    }

                    try {
                        int id = Integer.parseInt(values[0].trim());
                        String name = values[1].trim();
                        double marks = Double.parseDouble(values[2].trim());

                        students.add(new FileStudent(id, name, marks));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid data in row: " + line);
                    }
                }
            }

            for (FileStudent student : students) {
                if (student.id == 2) {
                    student.marks = 95.0;
                }
            }

            System.out.println("\nUpdated student records:");
            for (FileStudent student : students) {
                System.out.println(student);
            }

            try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
                for (FileStudent student : students) {
                    writer.write(student.toString());
                    writer.newLine();
                }
            }

            System.out.println("\nUpdated records saved in: " + outputFile.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }
}
