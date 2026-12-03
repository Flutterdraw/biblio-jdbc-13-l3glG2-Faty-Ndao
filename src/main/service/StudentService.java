package service;

import dao.StudentDAO;
import model.Student;

import java.util.List;
import java.util.Optional;

public class StudentService implements StudentDAO <Student, Integer> {
    @Override
    public Student save(Student st) {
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
