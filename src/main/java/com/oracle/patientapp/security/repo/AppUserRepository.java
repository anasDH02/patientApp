package com.oracle.patientapp.security.repo;

import com.oracle.patientapp.security.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author {ANAS DR}
 **/
public interface AppUserRepository extends JpaRepository<AppUser,String> {
    AppUser findByUsername(String username);
}
