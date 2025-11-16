package com.restaurent.repositories;

import com.restaurent.entities.User;
import com.restaurent.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

Optional<User>findFirstByEmail(String email);
User findByUserrole(UserRole userrole);
}
