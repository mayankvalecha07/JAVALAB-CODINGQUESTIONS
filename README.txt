JAVA LAB PLAN - ECLIPSE FILES

This folder contains 20 separate Java programs. Each program has its own main method.

HOW TO USE IN ECLIPSE
1. Create a Java Project named JavaLabPlan.
2. Under src, create a package named JavaLabPlan.
3. Copy p1.java to p20.java into that package.
4. Open any file and choose Run As > Java Application.

DATABASE PROGRAMS (p10 TO p16)
These programs use MySQL. Before running them:
1. Install MySQL and MySQL Connector/J.
2. Create the database:
   CREATE DATABASE javalab;
3. Add the Connector/J JAR to the Eclipse project's Build Path.
4. In p10.java to p16.java, replace USER and PASSWORD with your MySQL login.
5. Run p10 first. It creates the Student table.

Lab 16 also needs an Account table:
   CREATE TABLE Account (id INT PRIMARY KEY, balance DOUBLE);
   INSERT INTO Account VALUES (1, 5000), (2, 3000);

FILE HANDLING PROGRAM (p20)
Run p20 from Eclipse. It creates students.csv with sample data if the file is missing.
It updates one student's marks and saves the result in updated_students.csv.

The code uses the package name JavaLabPlan and is compatible with Java 8 or later.
