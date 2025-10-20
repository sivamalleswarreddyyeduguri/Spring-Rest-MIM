package com.zettamine.mi.service;

import java.util.Optional;

import com.zettamine.mi.entities.User;

public interface UserService {
		
	User FindByUserIdAndUserPassword(Integer id, String password);

	Optional<User> FindByUserId(Integer userId);
	
}
