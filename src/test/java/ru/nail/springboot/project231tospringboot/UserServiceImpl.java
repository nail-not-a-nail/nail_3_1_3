package ru.nail.springboot.project231tospringboot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.nail.springboot.project231tospringboot.dao.UserDAO;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.service.UserServiceImpl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserDAO userDAO;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        user.setPassword("rawPassword");
    }

    @Test
    void saveUser_shouldEncodePasswordAndCallDao() {
        when(passwordEncoder.encode("rawPassword")).thenReturn("encodedPassword");

        userService.saveUser(user);

        verify(passwordEncoder).encode("rawPassword");
        assertThat(user.getPassword()).isEqualTo("encodedPassword");
        verify(userDAO).saveUser(user);
    }

    @Test
    void updateUser_shouldUpdateFieldsAndEncodePasswordIfChanged() {
        User oldUser = new User();
        oldUser.setId(1L);
        oldUser.setName("OldName");
        oldUser.setSurname("OldSurname");
        oldUser.setUsername("olduser");
        oldUser.setPassword("oldEncoded");

        when(userDAO.getId(1L)).thenReturn(oldUser);
        when(passwordEncoder.encode("newPassword")).thenReturn("newEncoded");

        user.setName("NewName");
        user.setSurname("NewSurname");
        user.setUsername("newuser");
        user.setPassword("newPassword");

        userService.updateUser(user);

        assertThat(oldUser.getName()).isEqualTo("NewName");
        assertThat(oldUser.getSurname()).isEqualTo("NewSurname");
        assertThat(oldUser.getUsername()).isEqualTo("newuser");
        assertThat(oldUser.getPassword()).isEqualTo("newEncoded");
        verify(userDAO).updateUser(oldUser);
    }

    @Test
    void updateUser_shouldNotUpdatePasswordIfBlank() {
        User oldUser = new User();
        oldUser.setId(1L);
        oldUser.setPassword("oldEncoded");

        when(userDAO.getId(1L)).thenReturn(oldUser);

        user.setPassword("");

        userService.updateUser(user);

        assertThat(oldUser.getPassword()).isEqualTo("oldEncoded");
        verify(passwordEncoder, never()).encode(any());
        verify(userDAO).updateUser(oldUser);
    }

    @Test
    void deleteUser_shouldCallDao() {
        userService.deleteUser(1L);
        verify(userDAO).deleteUser(1L);
    }

    @Test
    void getById_shouldReturnUser() {
        when(userDAO.getId(1L)).thenReturn(user);
        User found = userService.getId(1L);
        assertThat(found).isEqualTo(user);
    }
}