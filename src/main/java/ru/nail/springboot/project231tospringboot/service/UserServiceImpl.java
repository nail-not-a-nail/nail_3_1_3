package ru.nail.springboot.project231tospringboot.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.nail.springboot.project231tospringboot.dao.UserDAO;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.models.Role;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserDAO userDAO;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;

    public UserServiceImpl(UserDAO userDAO, PasswordEncoder passwordEncoder, RoleService roleService) {
        this.userDAO = userDAO;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;
    }

    @Override
    public List<User> getAll() {
        return userDAO.getAll();
    }

    @Override
    public User getId(Long id) {
        return userDAO.getId(id);
    }

    @Override
    public User getByUsername(String username) {
        return userDAO.getByUsername(username);
    }

    @Override
    @Transactional
    public void saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userDAO.saveUser(user);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        userDAO.deleteUser(id);
    }

    @Override
    @Transactional
    public void updateUser(User user) {
        User oldUser = userDAO.getId(user.getId());
        if (oldUser == null) {
            return;
        }
        oldUser.setName(user.getName());
        oldUser.setSurname(user.getSurname());
        if (user.getUsername() != null && !user.getUsername().isBlank()) {
            oldUser.setUsername(user.getUsername());
        }
        oldUser.setRoles(user.getRoles());

        if (user.getPassword() != null
                && !user.getPassword().isBlank()) {
            oldUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userDAO.updateUser(oldUser);
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userDAO.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException(
                    "Пользователь не найден: " + username
            );
        }

        return user;
    }

    @Override
    public Set<Role> getRolesByIds(List<Long> roleIds) {
        Set<Role> roles = new HashSet<>();
        if (roleIds == null) {
            return roles;
        }
        for (Long roleId : roleIds) {
            Role role = roleService.getById(roleId);
            if (role != null) {
                roles.add(role);
            }
        }
        return roles;
    }

    @Override
    @Transactional
    public void createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userDAO.saveUser(user);
    }


}
