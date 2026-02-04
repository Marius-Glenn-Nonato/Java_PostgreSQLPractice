import data.dao.StudentDAO;
import data.entity.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        List<Student> students = new ArrayList<>();
        students = studentDAO.getAll();
        for (Student student : students) {
            System.out.println(student);
        }
        Optional<Student> studentOptional = studentDAO.getOne(1);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            System.out.println(student);
        }
    }
}