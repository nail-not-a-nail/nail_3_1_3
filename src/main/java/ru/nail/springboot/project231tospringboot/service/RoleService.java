package ru.nail.springboot.project231tospringboot.service;

import ru.nail.springboot.project231tospringboot.models.Role;

import java.util.List;
import java.util.Set;

public interface RoleService {

    List<Role> getAll();

    Role getById(Long id);

    Role getByName(String name);

    void save(Role role);

    Set<Role> getRolesByIds(List<Long> roleIds);
}
