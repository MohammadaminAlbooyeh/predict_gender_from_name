package com.pfe.user.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.pfe.user.model.entity.User;
import com.pfe.user.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @Test
    void listUsersReturnsAllUsers() {
        userService = new UserService(userRepository);
        User user = new User();
        user.setUsername("alice");
        when(userRepository.findAll()).thenReturn(List.of(user));

        List<User> result = userService.listUsers();

        assertThat(result).containsExactly(user);
    }

    @Test
    void getUserReturnsUserWhenFound() {
        userService = new UserService(userRepository);
        User user = new User();
        user.setId(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getUser(1L);

        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void getUserThrowsWhenNotFound() {
        userService = new UserService(userRepository);
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getUser(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("User not found");
    }

    @Test
    void createUserSavesAndReturnsUser() {
        userService = new UserService(userRepository);
        User user = new User();
        user.setUsername("bob");
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.createUser(user);

        assertThat(result).isEqualTo(user);
        verify(userRepository).save(user);
    }
}
