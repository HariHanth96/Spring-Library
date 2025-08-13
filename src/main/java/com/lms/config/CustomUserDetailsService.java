package com.lms.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.lms.entity.User;
import com.lms.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String gmail) throws UsernameNotFoundException {
        User user = repo.findByGmail(gmail);
        System.out.println("Logging in with gmail: " + gmail);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with gmail: " + gmail);
        }
        
        return new CustomUserDetails(user);
    }
}
