import data.dao.StudentDAO;
import data.entity.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();

        Optional<Student> studentOptional = studentDAO.getOne(1);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            System.out.println(student);
        }

        Student newStudent = new Student();

        System.out.print("Enter first name: ");
        Scanner scanner = new Scanner(System.in);
        newStudent.setFirst_name(scanner.nextLine());

        System.out.print("Enter last name: ");
        newStudent.setLast_name(scanner.nextLine());

        System.out.print("Enter email: ");
        newStudent.setEmail(scanner.nextLine());

        System.out.print("Enter age: ");
        newStudent.setAge(scanner.nextInt());
        scanner.nextLine(); // consume newline

        System.out.print("Enter course: ");
        newStudent.setCourse(scanner.nextLine());

        System.out.print("Enter year level: ");
        newStudent.setYear_level(scanner.nextInt());
        Student createdStudent = studentDAO.create(newStudent);

        if (createdStudent != null) {
            System.out.println("Created student:");
            System.out.println(createdStudent);
        }


        List<Student> students = studentDAO.getAll();
        for (Student student : students) {
            System.out.println(student);
        }


    }


}