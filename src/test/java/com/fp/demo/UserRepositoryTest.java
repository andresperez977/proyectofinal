package com.fp.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

        // Crear usuario
        User user = new User();
        user.setName("Andres");
        user.setPassword("1234");
        user.setBalance(100.0);
        user.setEmail("andres@gmail.com");
        user.setPhone(123456789);
        user.setAge("18");
        user.setGender("Masculino");
        user.setCity("Madrid");

        // Guardar usuario
        User savedUser = userRepository.save(user);

        // Verificaciones
        assertNotNull(savedUser.getId());
        assertEquals("Andres", savedUser.getName());
    }

    @Test
    void testFindUserById() {

        // Crear usuario
        User user = new User();
        user.setName("Carlos");
        user.setPassword("abcd");
        user.setBalance(200.0);
        user.setEmail("carlos@gmail.com");
        user.setPhone(987654321);
        user.setAge("20");
        user.setGender("Masculino");
        user.setCity("Barcelona");

        // Guardar usuario
        User savedUser = userRepository.save(user);

        // Buscar usuario
        Optional<User> result = userRepository.findById(savedUser.getId());

        // Verificaciones
        assertTrue(result.isPresent());
        assertEquals("Carlos", result.get().getName());
    }

	private void assertTrue(boolean present) {
		// TODO Auto-generated method stub
		
	}
}