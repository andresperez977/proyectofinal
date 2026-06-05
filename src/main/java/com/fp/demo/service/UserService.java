package com.fp.demo.service;

import java.util.List;
import com.fp.demo.domain.User;

public interface UserService {

    List<User> getAllUsers();

    User getUser(long id);

    User saveUser(User user);

    void deleteUser(Long id);
}
