package com.fp.demo;

import com.fp.demo.domain.User;
import com.fp.demo.repository.UserRepository;
import com.fp.demo.service.UserServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void getUser_ReturnsUser_WhenUserExists() {

        // Arrange
        Long id = 1L;

        User user = new User();
        user.setId(id);
        user.setName("Andres"); // cambia el atributo según tu clase User

        when(userRepository.findById(id))
                .thenReturn(Optional.of(user));

        // Act
        User result = userService.getUser(id);

        // Assert
        assertEquals(user, result);
        assertEquals(id, result.getId());
    }
}
