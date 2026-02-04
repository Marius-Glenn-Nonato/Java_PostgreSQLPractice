package data.dao;

import data.entity.Student;
import data.util.DatabaseUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class StudentDAO implements DAO<Student, Integer>{
    private static final Logger LOGGER = Logger.getLogger(StudentDAO.class.getName());
    private static final String SQL_GET_ALL_STUDENTS = "SELECT * FROM students";
    private static final String SQL_GET_STUDENT_BY_ID = "SELECT * FROM students WHERE student_id = ?";
    @Override
    public List<Student> getAll() {
        List<Student> students = new ArrayList<>();
        Connection conn = DatabaseUtils.getConnection();
        try(Statement statement = conn.createStatement()){
            ResultSet resultSet = statement.executeQuery(SQL_GET_ALL_STUDENTS);
            students = processResultSet(resultSet);
        }catch(SQLException e){
            DatabaseUtils.handleSQLException("StudentDAO.getAll()", e, LOGGER);
        }
        return students;
    }

    @Override
    public Student create(Student entity) {
        return null;
    }

    @Override
    public Optional<Student> getOne(Integer student_id) {
        try(PreparedStatement statement = DatabaseUtils.getConnection().prepareStatement(SQL_GET_STUDENT_BY_ID)){
            statement.setInt(1, student_id);
            ResultSet resultSet = statement.executeQuery();
            List<Student> students = processResultSet(resultSet);
            if(!students.isEmpty()){
                return Optional.of(students.get(0));
            }
        }catch(SQLException e){
            DatabaseUtils.handleSQLException("StudentDAO.getOne()", e, LOGGER);
        }
        return Optional.empty();
    }

    @Override
    public Student update(Student entity) {
        return null;
    }

    @Override
    public void delete(Integer integer) {

    }
    private List<Student> processResultSet(ResultSet rs) throws SQLException {
        List<Student> students = new ArrayList<>();
        while (rs.next()) {
            Student student = new Student();
            student.setStudent_id(rs.getInt("student_id"));
            student.setFirst_name(rs.getString("first_name"));
            student.setLast_name(rs.getString("last_name"));
            student.setEmail(rs.getString("email"));
            student.setAge(rs.getInt("age"));
            student.setCourse(rs.getString("course"));
            student.setYear_level(rs.getInt("year_level"));
            students.add(student);
        }
        return students;
    }
}
