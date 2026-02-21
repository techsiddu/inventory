package com.school.inventory.auth;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.school.inventory.user.User;
import com.school.inventory.user.UserRepository;
import org.springframework.security.oauth2.core.user.OAuth2User;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;

    public OAuth2LoginSuccessHandler(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();

        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");
        String googleid=oauthUser.getAttribute("sub");
        String pictureUrl = oauthUser.getAttribute("picture");
        

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            // ✅ First time login → Create user
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setFull_name(name);
            newUser.setPictureUrl(pictureUrl);
            newUser.setGoogle_id(googleid);
            newUser.setIs_active(1); // Set active status to 1 (active)
            newUser.setRole_id(2); // Default role (e.g., 2 for regular user)  
            newUser.setCreatedAt(LocalDateTime.now());
            newUser.setUpdatedAt(LocalDateTime.now());
            System.out.println(newUser.toString());
            userRepository.save(newUser);
        } else {
            // ✅ Second time login → Update only picture + updatedAt
            User existingUser = optionalUser.get();

            existingUser.setPictureUrl(pictureUrl);
            existingUser.setUpdatedAt(LocalDateTime.now());
            System.out.println(existingUser.toString());
            userRepository.save(existingUser);
        }
         
        response.sendRedirect("http://localhost:3000/login-success?email=" + email);
    }
    

}

