package service;

import dao.LoanDAO;
import model.Loan;

import java.util.List;
import java.util.Optional;

public class LoanService implements LoanDAO<Loan, Integer> {
    @Override
    public Loan save(Loan entity) {
        return null;
    }

    @Override
    public Optional<Loan> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public List<Loan> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Loan entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
