package ru.nail.springboot.project231tospringboot;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.nail.springboot.project231tospringboot.dao.RoleDAO;
import ru.nail.springboot.project231tospringboot.models.Role;
import ru.nail.springboot.project231tospringboot.service.RoleServiceImpl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoleServiceImplTest {

    @Mock
    private RoleDAO roleDAO;

    @InjectMocks
    private RoleServiceImpl roleService;

    @Test
    void getAll_shouldReturnAllRoles() {
        roleService.getAll();
        verify(roleDAO).getAll();
    }

    @Test
    void getById_shouldReturnRole() {
        Role role = new Role();
        role.setId(1L);
        when(roleDAO.getById(1L)).thenReturn(role);

        Role found = roleService.getById(1L);
        assertThat(found).isEqualTo(role);
    }
}