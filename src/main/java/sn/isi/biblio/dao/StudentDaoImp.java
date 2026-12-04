package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Student;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class StudentDaoImp implements StudentDao<Student, Integer> {
    private DatabaseConnection db = new DatabaseConnection();
    private ResultSet rs;
    private int ok;

    @Override
    public Student save(Student st) {
        String sql = "INSERT INTO students VALUES(NULL, ?, ?, ?, ?, ?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, st.getStudentNumber());
            db.getPstm().setString(2, st.getLastName());
            db.getPstm().setString(3, st.getFirstName());
            db.getPstm().setString(4, st.getEmail());
            db.getPstm().setString(5, st.getProgram());
            db.getPstm().setString(6, st.getLevel());
            ok = db.ExecuteUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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
