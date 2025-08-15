package com.spring.tasks.service;

import java.util.List;
import java.util.Optional;

public interface BaseService<T, I> {
    void save(T entity);
    T update(T entity);
    void deleteById(I id);
    void delete(T entity);
    Optional<T> findById(I id);
    int getAllCount();
    List<T> findAll();
    List<T> findPage(int pageNumber, int pageSize);
}
