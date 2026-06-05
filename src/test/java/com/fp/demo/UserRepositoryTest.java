package com.fp.demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.fp.demo.domain.User;
import com.fp.demo.repository.UserRepository;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUser() {

        User user = new User();

        user.setName("Andres");
        user.setEmail("andres@gmail.com");
        user.setPassword("1234");
        user.setPhone("123456789");
        user.setAge(18);
        user.setGender("Masculino");
        user.setCity("Madrid");
        user.setBalance(100.0);

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("Andres", savedUser.getName());
    }

    @Test
    void testFindUserById() {

        User user = new User();
        user.setName("Carlos");

        User savedUser = userRepository.save(user);

        Optional<User> result =
                userRepository.findById(savedUser.getId());

        assertTrue(result.isPresent());
        assertEquals("Carlos", result.get().getName());
    }

    @Test
    void testFindAllUsers() {

        User user1 = new User();
        user1.setName("Juan");

        User user2 = new User();
        user2.setName("Pedro");

        userRepository.save(user1);
        userRepository.save(user2);

        List<User> users = userRepository.findAll();

        assertFalse(users.isEmpty());
    }

    @Test
    void testUpdateUser() {

        User user = new User();
        user.setName("Andres");

        User savedUser = userRepository.save(user);

        savedUser.setName("Andres Modificado");

        User updatedUser =
                userRepository.save(savedUser);

        assertEquals(
                "Andres Modificado",
                updatedUser.getName());
    }

    @Test
    void testDeleteUser() {

        User user = new User();
        user.setName("Eliminar");

        User savedUser = userRepository.save(user);

        userRepository.deleteById(savedUser.getId());

        Optional<User> result =
                userRepository.findById(savedUser.getId());

        assertFalse(result.isPresent());
    }
}