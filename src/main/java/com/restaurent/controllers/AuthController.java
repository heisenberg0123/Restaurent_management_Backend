package com.restaurent.controllers;


import com.restaurent.Util.JwtUtil;
import com.restaurent.dtos.AuthentificationRequest;
import com.restaurent.dtos.AuthtificationResponse;
import com.restaurent.dtos.SignupRequest;
import com.restaurent.dtos.UserDto;
import com.restaurent.entities.User;
import com.restaurent.repositories.UserRepository;
import com.restaurent.services.auth.AuthService;
import com.restaurent.services.auth.jwt.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    public final  AuthService authService;
    final UserService userService;
final AuthenticationManager authenticationManager;
final JwtUtil jwtUtil;
final  UserRepository user;

    public AuthController(AuthService authService, UserService userService, @Lazy AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserRepository user) {
        this.authService = authService;
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.user = user;
    }


    @PostMapping("/signup")

    public ResponseEntity<?> singupUser(@RequestBody SignupRequest  SignupRequest){

        UserDto createuserDto= authService.createUser(SignupRequest);

        if(createuserDto==null){
            return  new ResponseEntity<>("user not created try again", HttpStatus.BAD_REQUEST);
        }
        {
            return new ResponseEntity<>(createuserDto,HttpStatus.CREATED);
        }

    }








    @PostMapping("/login")

    public AuthtificationResponse createAuthtificationToken(@RequestBody AuthentificationRequest authentificationRequest,HttpServletResponse response) throws IOException {
try {

    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authentificationRequest.getEmail(),authentificationRequest.getPassword()));
}catch (BadCredentialsException e){
    throw new BadCredentialsException("incorrect username or Password");
}catch (DisabledException disabledException){
    response.sendError(HttpServletResponse.SC_NOT_FOUND,"user not active ");
    return null;
}
final UserDetails userDetails1=userService.loadUserByUsername(authentificationRequest.getEmail());
final  String jwt=jwtUtil.generateToken(userDetails1);
        Optional<User>optionalUser=user.findFirstByEmail(userDetails1.getUsername());
        AuthtificationResponse authtificationResponse=new AuthtificationResponse();
        if(optionalUser.isPresent()){
            authtificationResponse.setJwt(jwt);
            authtificationResponse.setUserRole(optionalUser.get().getUserrole());
            authtificationResponse.setUserId(optionalUser.get().getId());
        }
return  authtificationResponse;
    }
}
