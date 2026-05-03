package com.example.SecurityDemo;

import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Autowired
    AuthenticationManager manager;
    @Autowired
    JWTUtil jwtUtil;
@PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequest request){
    try{
        System.out.println("In token");
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword())
        );
        return jwtUtil.generateToken(request.getUsername());
    }
    catch (Exception e){
        return e.getMessage();
    }
}

}
