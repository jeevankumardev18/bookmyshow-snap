package com.ms.auth.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ms.auth.dto.loginRequestDto;
import com.ms.auth.jwtUtil.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController 
{
	private JwtUtil jwtUtil;
	public AuthController(JwtUtil jwtUtil) 
	{
        this.jwtUtil = jwtUtil;
    }

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody loginRequestDto dto)
	{
		
		if ("jeevan".equals(dto.getUsername())
	            && "Qwerty123".equals(dto.getPassword())) {

			return ResponseEntity.ok(jwtUtil.generateToken(dto.getUsername()));

	    }

	    throw new RuntimeException("Invalid Credentials");
		
	}
}
