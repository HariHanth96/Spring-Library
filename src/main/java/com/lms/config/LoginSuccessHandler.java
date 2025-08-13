package com.lms.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.lms.entity.User;
import com.lms.service.MailService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {
    @Autowired
    private MailService gmailService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
//authentication: This object contains details about the current login session (Spring Security gives it automatically).
//getPrincipal(): This returns the logged-in user object.
//Since you’re using a custom CustomUserDetails class (that likely wraps your UserEntity)
        User u=userDetails.getUser();
        String email = u.getGmail();
        String username = u.getName();

        // Send login email
//        gmailService.sendAccountLoginEmail(email, username);
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
//        response.sendRedirect("/home"); 

        if ("ROLE_ADMIN".equals(role)) {
            response.sendRedirect("/admin");
        }
        else  
            response.sendRedirect("/home");
        
    }
}
