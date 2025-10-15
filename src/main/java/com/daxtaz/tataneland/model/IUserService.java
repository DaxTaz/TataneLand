package com.daxtaz.tataneland.model;

import java.util.Optional;

public interface IUserService {

	Optional<User> findUserById(Integer id);
	
}
