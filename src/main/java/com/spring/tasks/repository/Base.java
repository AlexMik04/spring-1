package com.spring.tasks.repository;

import java.util.List;
import java.util.Optional;

public interface Base<T, I> {
    void save(T entity);
    Optional<T> findById(I id);
    T update(T entity);
    void deleteById(I id);
    void delete(T entity);
    int getAllCount();
    List<T> findAll();
    List<T> findPage(int pageNumber, int pageSize);
}
