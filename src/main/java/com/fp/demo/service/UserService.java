package com.fp.demo.service;

import com.fp.demo.domain.User;

/**
 * service layer : it is in charge of business logic
* @author Andrés
* 2 jun 2026
 */

public interface UserService {

	User getUser(long id);

	User saveUser(User user);

}
