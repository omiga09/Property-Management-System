package com.example.Property.Management.System.service;

import com.example.Property.Management.System.dto.LoginDto;
import com.example.Property.Management.System.entity.Seller;
import com.example.Property.Management.System.repository.SellerRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final SellerRepository sellerRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthService(SellerRepository sellerRepository, PasswordEncoder passwordEncoder) {
        this.sellerRepository = sellerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(LoginDto loginDto) {
        Seller seller = sellerRepository.findByEmail(loginDto.getEmail());
        if (seller == null) {
            throw new UsernameNotFoundException("Wrong username or password");
        }

        boolean isPasswordCorrect = passwordEncoder.matches(loginDto.getPassword(), seller.getPassword());
        if (!isPasswordCorrect) {
            throw new BadCredentialsException("Wrong username or password");
        }

        return "Login Success!";
    }
}