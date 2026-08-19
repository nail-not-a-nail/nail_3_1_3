package ru.nail.springboot.project231tospringboot.dao;

import ru.nail.springboot.project231tospringboot.models.Role;

import java.util.List;

public interface RoleDAO {

    List<Role> getAll();

    Role getById(Long id);

    Role getByName(String name);

    void save(Role role);
}
