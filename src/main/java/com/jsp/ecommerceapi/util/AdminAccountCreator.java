package com.jsp.ecommerceapi.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.UserRoleAuthorizationInterceptor;

import com.jsp.ecommerceapi.entity.User;
import com.jsp.ecommerceapi.enums.UserRole;
import com.jsp.ecommerceapi.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class AdminAccountCreator implements CommandLineRunner{

	private final UserRepository userRepository;
	private final PasswordEncoder passwordencoder;
	
	@Value("${admin.email}")
	private String adminEmail;
	@Value("${admin.password}")
	private String adminPassword;
	@Value("${admin.mobile}")
	private Long adminMobile;
	@Value("${admin.username}")
	private String adminUserName;
	@Override
	public void run(String... args) throws Exception {
		
		log.info("Admin Account craetion started");
		if(userRepository.existsByEmail(adminEmail))
		{
			log.info("Admin account already exists");
		}
		else
		{
			User user = new User();
			user.setActive(true);
			user.setEmail(adminEmail);
			user.setMobile(adminMobile);
			user.setUsername(adminUserName);
			user.setPassword(passwordencoder.encode(adminPassword));
			user.setRole(UserRole.ADMIN);
			
			userRepository.save(user);
			log.info("Admin Account creation success!"+adminUserName);
			
		}
	}
 
}
