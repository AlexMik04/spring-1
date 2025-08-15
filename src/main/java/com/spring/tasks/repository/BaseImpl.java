package com.spring.tasks.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import com.spring.tasks.util.valid.ValidObjects;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public abstract class BaseImpl<T, I> implements Base<T, I> {
    @PersistenceContext
    protected EntityManager entityManager;

    private final Class<T> entityClass;

    protected BaseImpl(Class<T> entityClass) {
        this.entityClass = Objects.requireNonNull(entityClass, entityClass.getName() + " can not be null");
    }

    @Override
    @Transactional
    public void save(T entity) {
        Objects.requireNonNull(entity, entity.getClass() + " cannot be null");

        entityManager.persist(entity);
    }

    @Override
    public Optional<T> findById(I id) {
        Objects.requireNonNull(id, "ID cannot be null");

        if (ValidObjects.isWholeNumberType(id)) {
            Number index = (Number) id;
            if (index.longValue() < 0) {
                throw new IllegalArgumentException("ID cannot be < 0");
            }
        }

        return Optional.ofNullable(entityManager.find(entityClass, id));
    }

    @Override
    @Transactional
    public T update(T entity) {
        Objects.requireNonNull(entity, entity.getClass() + " cannot be null");

        return entityManager.merge(entity);
    }

    @Override
    @Transactional
    public void deleteById(I id) {
        Objects.requireNonNull(id, "ID cannot be null");

        findById(id).ifPresent(entityManager::remove);
    }

    @Override
    @Transactional
    public void delete(T entity) {
        Objects.requireNonNull(entity, entity.getClass() + " cannot be null");

        entityManager.remove(entity);
    }

    @Override
    @Transactional
    public int getAllCount() {
        Long count = entityManager
                .createQuery("SELECT COUNT(e) FROM " + entityClass.getName() + " e", Long.class)
                .getSingleResult();

        return count.intValue();
    }

    @Override
    public List<T> findAll() {
        return entityManager
                .createQuery("FROM " + entityClass.getName(), entityClass)
                .getResultList();
    }

    @Override
    public List<T> findPage(int pageNumber, int pageSize) {
        if (pageNumber < 0) {
            throw new IllegalArgumentException("Page number cannot be < 0");
        }

        if (pageSize <= 0) {
            throw new IllegalArgumentException("Page size cannot be <= 0");
        }

        return entityManager
                .createQuery("FROM " + entityClass.getName(), entityClass)
                .setFirstResult(pageNumber * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
    }
}
