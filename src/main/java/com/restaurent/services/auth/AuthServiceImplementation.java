package com.restaurent.services.auth;


import com.restaurent.dtos.SignupRequest;
import com.restaurent.dtos.UserDto;
import com.restaurent.entities.User;
import com.restaurent.enums.UserRole;
import com.restaurent.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;





@Service
public class AuthServiceImplementation implements AuthService{

    private final UserRepository userRepository;

    private   BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public AuthServiceImplementation(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


@PostConstruct
    public  void  createAdminAccount(){
User adminacount=userRepository.findByUserrole(UserRole.admin);
if(adminacount==null){
    User user=new User();
    user.setUserrole(UserRole.admin);
    user.setName("admin");
    user.setPassword(new BCryptPasswordEncoder().encode("123"));
    user.setEmail("admin@test.com");
    user.set
    userRepository.save(user);
}

    }
    @Override
    public UserDto createUser(SignupRequest signupRequest) {
        User user=new User();
        user.setName(signupRequest.getName());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(encoder.encode(signupRequest.getPassword()));
        user.setUserrole(UserRole.customer);
        User createUser=userRepository.save(user);
         UserDto userDto=new UserDto();
         userDto.setName(createUser.getName());
         userDto.setEmail(createUser.getEmail());
         userDto.setId(createUser.getId());
         userDto.setUserrole(createUser.getUserrole());
         return userDto;


    }
}
