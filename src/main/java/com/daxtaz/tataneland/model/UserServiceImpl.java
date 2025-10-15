package com.daxtaz.tataneland.model;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserServiceImpl implements IUserService {

	@Autowired
	private IUserDao userDao;

	public UserServiceImpl(IUserDao userDao) {
		super();
		this.userDao = userDao;
	}
	
	public Optional<User> findUserById(Integer id) {
		return userDao.findById(id);
	}
	
}
