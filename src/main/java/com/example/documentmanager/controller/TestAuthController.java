package com.example.documentmanager.controller;

import com.example.documentmanager.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class TestAuthController {
    
    @Autowired
    private CustomUserDetailsService userDetailsService;
    
    @PostMapping("/test-login")
    public String testLogin(@RequestParam String username, 
                           HttpServletRequest request, 
                           Model model) {
        try {
            // Load the user details from our custom service
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            
            // Create authentication token
            Authentication auth = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());
            
            // Set the authentication in security context
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            securityContext.setAuthentication(auth);
            SecurityContextHolder.setContext(securityContext);
            
            // Store security context in session
            HttpSession session = request.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, securityContext);
            
            // Redirect to home page (document manager)
            return "redirect:/";
            
        } catch (Exception e) {
            // If user doesn't exist in database, create a simple authentication
            // This is for testing purposes only
            UserDetails testUser = org.springframework.security.core.userdetails.User.builder()
                    .username(username)
                    .password("")
                    .authorities("USER")
                    .build();
            
            Authentication auth = new UsernamePasswordAuthenticationToken(
                    testUser, null, testUser.getAuthorities());
            
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            securityContext.setAuthentication(auth);
            SecurityContextHolder.setContext(securityContext);
            
            HttpSession session = request.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, securityContext);
            
            return "redirect:/";
        }
    }
    
    @GetMapping("/test-auth")
    public String testAuthPage() {
        return "test-auth";
    }
}
