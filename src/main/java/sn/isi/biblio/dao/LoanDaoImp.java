package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;

import java.util.List;
import java.util.Optional;

public class LoanDaoImp implements LoanDao<Loan, Integer> {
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
