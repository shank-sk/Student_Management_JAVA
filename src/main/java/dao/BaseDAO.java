package dao;

import util.hibernate;

import java.util.List;

public abstract class BaseDAO<T> {

  private final Class<T> entityClass;

  protected BaseDAO(Class<T> entityClass) {
    this.entityClass = entityClass;
  }

  protected T save(T entity) {
    return hibernate.executeInTransaction(session -> {
      session.persist(entity);
      return entity;
    });
  }

  protected T findById(int id) {
    return hibernate.executeInSession(session -> session.get(entityClass, id));
  }

  protected List<T> findAll() {
    return hibernate.executeInSession(
        session -> session.createQuery("from " + entityClass.getSimpleName(), entityClass).list());
  }

  protected T update(T entity) {
    return hibernate.executeInTransaction(session -> session.merge(entity));
  }

  protected boolean deleteById(int id) {
    return hibernate.executeInTransaction(session -> {
      T entity = session.get(entityClass, id);
      if (entity == null) {
        return false;
      }
      session.remove(entity);
      return true;
    });
  }
}
