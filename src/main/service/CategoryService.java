package service;

import dao.CategoryDAO;
import model.Category;

import java.util.List;
import java.util.Optional;

public class CategoryService implements CategoryDAO<Category, Integer> {
    @Override
    public Category save(Category entity) {
        return null;
    }

    @Override
    public Optional<Category> findById(Integer integer) {
        return Optional.empty();
    }

    @Override
    public List<Category> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Category entity) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }
}
