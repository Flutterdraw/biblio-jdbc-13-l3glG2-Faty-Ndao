package service;

import config.DatabaseConnection;
import dao.StudentDAO;
import model.Student;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

public class StudentService implements StudentDAO <Student, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private ResultSet rs;
    private int ok;

    @Override
    public Student save(Student st) {
        String sql = "INSERT INTO students ()";
        return st;
    }

    @Override
    public Optional<Student> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public List<Student> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Student entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
