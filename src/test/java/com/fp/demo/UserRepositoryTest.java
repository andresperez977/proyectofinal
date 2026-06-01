package com.fp.demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.fp.demo.domain.User;
import com.fp.demo.repository.UserRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    // CREAR USUARIO
    @Test
    void testSaveUser() {

        User user = new User();
        user.setName("Andres");
        user.setPassword("1234");
        user.setBalance(100);
        user.setEmail("andres@gmail.com");
        user.setPhone(123456789);
        user.setAge("18");
        user.setGender("Masculino");
        user.setCity("Madrid");

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("Andres", savedUser.getName());
    }

    // MOSTRAR USUARIO POR ID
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

    // MOSTRAR TODOS LOS USUARIOS
    @Test
    void testFindAllUsers() {

        User user1 = new User();
        user1.setName("Andres");

        User user2 = new User();
        user2.setName("Carlos");

        userRepository.save(user1);
        userRepository.save(user2);

        List<User> users = userRepository.findAll();

        assertFalse(users.isEmpty());
        assertTrue(users.size() >= 2);
    }

    // EDITAR USUARIO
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

    // ELIMINAR USUARIO
    @Test
    void testDeleteUser() {

        User user = new User();
        user.setName("UsuarioEliminar");

        User savedUser = userRepository.save(user);

        userRepository.deleteById(savedUser.getId());

        Optional<User> result =
                userRepository.findById(savedUser.getId());

        assertFalse(result.isPresent());
    }

    // INICIO DE SESIÓN
    @Test
    void testLogin() {

        User user = new User();
        user.setName("Andres");
        user.setEmail("andres@gmail.com");
        user.setPassword("1234");

        userRepository.save(user);

        Optional<User> login =
                userRepository.findByEmailAndPassword(
                        "andres@gmail.com",
                        "1234");

        assertTrue(login.isPresent());
        assertEquals("Andres", login.get().getName());
    }

}