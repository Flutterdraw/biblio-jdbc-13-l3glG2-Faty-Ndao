package dao;

import java.util.List;
import java.util.Optional;

public interface CategoryDAO <T, ID> {
    T save(T entity);
    // INSERT, renvoie l'entité avec son id généré
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean update(T entity);
    boolean deleteById(ID id);
}