package com.fp.demo;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.fp.demo.domain.User;
import com.fp.demo.repository.UserRepository;
import com.fp.demo.service.UserServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void testGetUser() {

        User user = new User();

        user.setName("Andres");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = userService.getUser(1L);

        assertEquals("Andres", result.getName());
    }

    @Test
    void testSaveUser() {

        User user = new User();

        user.setName("Andres");

        when(userRepository.save(user))
                .thenReturn(user);

        User saved = userService.saveUser(user);

        assertNotNull(saved);
    }

    @Test
    void testDeleteUser() {

        userService.deleteUser(1L);

        verify(userRepository, times(1))
                .deleteById(1L);
    }
}