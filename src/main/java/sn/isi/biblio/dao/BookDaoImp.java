package sn.isi.biblio.dao;

import sn.isi.biblio.model.Book;

import java.util.List;
import java.util.Optional;

public class BookDaoImp implements BookDao<Book, Integer> {
    @Override
    public Book save(Book entity) {
        return null;
    }

    @Override
    public Optional<Book> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public List<Book> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Book entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
