package com.spring.tasks.service;

import com.spring.tasks.repository.Base;

import java.util.List;
import java.util.Optional;

public abstract class BaseServiceImpl<T, I> implements BaseService<T, I> {
    protected final Base<T, I> dao;

    protected BaseServiceImpl(Base<T, I> dao) {
        this.dao = dao;
    }

    @Override
    public void save(T entity) {
        dao.save(entity);
    }

    @Override
    public T update(T entity) {
        return dao.update(entity);
    }

    @Override
    public void deleteById(I id) {
        dao.deleteById(id);
    }

    @Override
    public void delete(T entity) {
        dao.delete(entity);
    }

    @Override
    public Optional<T> findById(I id) {
        return dao.findById(id);
    }

    @Override
    public int getAllCount() {
        return dao.getAllCount();
    }

    @Override
    public List<T> findAll() {
        return dao.findAll();
    }

    @Override
    public List<T> findPage(int pageNumber, int pageSize) {
        return dao.findPage(pageNumber, pageSize);
    }
}

