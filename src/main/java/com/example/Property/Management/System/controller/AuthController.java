package com.example.Property.Management.System.controller;

import com.example.Property.Management.System.JwtUtil;
import com.example.Property.Management.System.dto.LoginDto;
import com.example.Property.Management.System.dto.LoginRequest;
import com.example.Property.Management.System.dto.LoginResponse;
import com.example.Property.Management.System.entity.Seller;
import com.example.Property.Management.System.repository.SellerRepository;
import com.example.Property.Management.System.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
        Seller seller = sellerRepository.findByEmail(loginDto.getEmail());

        if (seller == null || !passwordEncoder.matches(loginDto.getPassword(), seller.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Wrong password or Username");
        }

        String token = jwtUtil.generateToken(seller);
        return ResponseEntity.ok(new LoginResponse(token));
    }
}
