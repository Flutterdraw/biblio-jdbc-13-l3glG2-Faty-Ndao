package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;

import java.util.List;
import java.util.Optional;

public class AuthorDaoImp implements AuthorDao<Author, Integer> {
    @Override
    public Author save(Author entity) {
        return null;
    }

    @Override
    public Optional<Author> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public List<Author> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Author entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
