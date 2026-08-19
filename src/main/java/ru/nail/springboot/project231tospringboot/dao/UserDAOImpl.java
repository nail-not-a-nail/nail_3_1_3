package ru.nail.springboot.project231tospringboot.dao;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.nail.springboot.project231tospringboot.models.User;

import java.util.List;

@Repository
public class UserDAOImpl implements UserDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<User> getAll() {
        return entityManager
                .createQuery(
                        "select distinct u from User u left join fetch u.roles",
                        User.class)
                .getResultList();
    }

    @Override
    public User getId(Long id) {
        return entityManager.find(User.class, id);
    }

    @Override
    public User getByUsername(String username) {
        List<User> users = entityManager
                .createQuery(
                        "select distinct u from User u " +
                                "left join fetch u.roles " +
                                "where u.username = :username",
                        User.class)
                .setParameter("username", username)
                .getResultList();

        return users.isEmpty() ? null : users.get(0);
    }

    @Override
    public void saveUser(User user) {
        entityManager.persist(user);
    }

    @Override
    public void deleteUser(Long id) {
        User user = getId(id);
        if (user != null) {
            entityManager.remove(user);
        }
    }

    @Override
    public void updateUser(User user) {
        entityManager.merge(user);
    }
}

