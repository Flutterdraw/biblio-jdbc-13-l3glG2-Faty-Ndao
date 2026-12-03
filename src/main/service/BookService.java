package service;

import dao.BookDAO;
import model.Book;

import java.util.List;
import java.util.Optional;

public class BookService implements BookDAO<Book, Integer> {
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
