package com.oracle.patientapp.security.service;

import com.oracle.patientapp.security.entities.AppRole;
import com.oracle.patientapp.security.entities.AppUser;

/**
 * @author {ANAS DR}
 **/
public interface AccountService {
    AppUser addNewUser(String username, String password, String email, String confirmPassword);
    AppRole addNewRole(String role);
    void addRoleToUdser(String username, String role);
    void removeRoleFromUser(String username, String role);
    AppUser loadUserByUsername(String username);

}
