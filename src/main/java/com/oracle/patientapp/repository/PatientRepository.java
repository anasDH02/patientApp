package com.oracle.patientapp.repository;

import com.oracle.patientapp.entities.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author {ANAS DR}
 **/

@Repository

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Page<Patient> findByNomContainsIgnoreCaseOrPrenomContainsIgnoreCase(String nom, String prenom,Pageable pageable);
}
