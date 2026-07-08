package org.example.dao;

import org.example.config.HibernateUtil;
import org.example.exception.DatabaseException;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Optional;

public abstract class GenericDAOImpl<T, ID> implements GenericDAO<T, ID> {
    protected Class<T> entityClass;

    @SuppressWarnings("unchecked")
    public GenericDAOImpl() {
        this.entityClass = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    @Override
    public T save(T entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DatabaseException("Failed to save " + entityClass.getSimpleName(), e);
        }

    }

    @Override
    public T update(T entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            T updated = session.merge(entity);
            tx.commit();
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DatabaseException("Failed to update " + entityClass.getSimpleName(), e);
        }
    }

    @Override
    public void delete(ID id){
        Transaction tx = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            tx = session.beginTransaction();
            T entity = session.find(entityClass, id);

            if(entity!=null){
                session.remove(entity);
            }
            tx.commit();
        }catch(Exception e){
            if(tx!=null) tx.rollback();
            throw new DatabaseException("Failed to delete " + entityClass.getSimpleName(), e);
        }
    }

    @Override
    public Optional<T> findById(ID id){
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return Optional.ofNullable(session.find(entityClass, id));
        }catch(Exception e){
            throw new DatabaseException("Failed to find " + entityClass.getSimpleName(), e);
        }
    }


    public List<T> findAll(){
        try(Session session =HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM " + entityClass.getSimpleName(), entityClass).getResultList();
        }catch (Exception e){
            throw new DatabaseException("Failed to fetch " + entityClass.getSimpleName(), e);
        }
    }
}
