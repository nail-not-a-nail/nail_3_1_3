package ru.nail.springboot.project231tospringboot.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.nail.springboot.project231tospringboot.dao.RoleDAO;
import ru.nail.springboot.project231tospringboot.models.Role;

import java.util.List;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleDAO roleDAO;

    public RoleServiceImpl(RoleDAO roleDAO) {
        this.roleDAO = roleDAO;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Role> getAll() {
        return roleDAO.getAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Role getById(Long id) {
        return roleDAO.getById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Role getByName(String name) {
        return roleDAO.getByName(name);
    }

    @Override
    public void save(Role role) {
        roleDAO.save(role);
    }
}
