package com.oracle.patientapp.security.repo;

import com.oracle.patientapp.security.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author {ANAS DR}
 **/
public interface AppRoleRepository extends JpaRepository<AppRole,String> {

}
