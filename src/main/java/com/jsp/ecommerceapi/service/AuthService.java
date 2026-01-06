package com.jsp.ecommerceapi.service;

import java.util.Map;

import com.jsp.ecommerceapi.dto.LoginDto;

public interface AuthService {

	Map<String, Object> login(LoginDto loginDto);

}
