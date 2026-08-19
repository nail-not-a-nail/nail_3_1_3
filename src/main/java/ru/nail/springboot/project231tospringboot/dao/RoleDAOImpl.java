package ru.nail.springboot.project231tospringboot.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.nail.springboot.project231tospringboot.models.Role;

import java.util.List;

@Repository
public class RoleDAOImpl implements RoleDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Role> getAll() {
        return entityManager
                .createQuery("select r from Role r", Role.class)
                .getResultList();
    }

    @Override
    public Role getById(Long id) {
        return entityManager.find(Role.class, id);
    }

    @Override
    public Role getByName(String name) {
        List<Role> roles = entityManager
                .createQuery(
                        "select r from Role r where r.name = :name",
                        Role.class
                )
                .setParameter("name", name)
                .getResultList();

        return roles.isEmpty() ? null : roles.get(0);
    }

    @Override
    public void save(Role role) {
        entityManager.persist(role);
    }
}
