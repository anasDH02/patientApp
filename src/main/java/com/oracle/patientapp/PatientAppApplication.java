package com.oracle.patientapp;

import com.oracle.patientapp.entities.Patient;
import com.oracle.patientapp.repository.PatientRepository;
import com.oracle.patientapp.security.service.AccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

import java.util.Date;
import java.util.List;

@SpringBootApplication

public class PatientAppApplication {

    public static void main(String[] args) {

        SpringApplication.run(PatientAppApplication.class, args);
    }


    @Bean
    CommandLineRunner start(PatientRepository patientRepository) {
        return args -> {
            System.out.println("Hello Spring");

            patientRepository.save(new Patient(null,"ahmed","ahmed",new Date(), true,56));
            patientRepository.save(new Patient(null,"hiba","hiba",new Date(), true,50));
            patientRepository.save(new Patient(null,"meriem","mery",new Date(), true,70));
            patientRepository.save(new Patient(null,"soukaina","ahmed",new Date(), true,63));
            patientRepository.save(new Patient(null,"hamza","atir",new Date(), true,56));
            patientRepository.save(new Patient(null,"hiba","hiba",new Date(), true,50));
            patientRepository.save(new Patient(null,"meriem","mery",new Date(), true,70));
            patientRepository.save(new Patient(null,"soukaina","ahmed",new Date(), true,63));
            patientRepository.save(new Patient(null,"hamza","atir",new Date(), true,56));
            patientRepository.save(new Patient(null,"hiba","hiba",new Date(), true,50));
            patientRepository.save(new Patient(null,"meriem","mery",new Date(), true,70));
            patientRepository.save(new Patient(null,"soukaina","ahmed",new Date(), true,63));
            patientRepository.save(new Patient(null,"hamza","atir",new Date(), true,56));



            List<Patient> patients = patientRepository.findAll();
            patients.forEach(patient -> {
                System.out.println(patient.toString());
            });


        };
    }




    //@Bean
        CommandLineRunner commandLineRunner(JdbcUserDetailsManager jdbcUserDetailsManager) {
            PasswordEncoder passwordEncoder= passwordEncoder();
            return args -> {


                if (!jdbcUserDetailsManager.userExists("anas")) {
                    jdbcUserDetailsManager.createUser(
                            User.withUsername("anas")
                                    .password(passwordEncoder.encode("1234"))
                                    .roles("USER")
                                    .build()
                    );
                }

                if (!jdbcUserDetailsManager.userExists("anesko")) {
                    jdbcUserDetailsManager.createUser(
                            User.withUsername("anesko")
                                    .password(passwordEncoder.encode("5678"))
                                    .roles("USER")
                                    .build()
                    );
                }

                if (!jdbcUserDetailsManager.userExists("admin")) {
                    jdbcUserDetailsManager.createUser(
                            User.withUsername("admin")
                                    .password(passwordEncoder.encode("admin"))
                                    .roles("USER", "ADMIN")
                                    .build()
                    );
                }
            };
        }

        @Bean
        CommandLineRunner commandLineRunnerUserDetails(AccountService accountService) {
            return  args -> {
                accountService.addNewRole("USER");
                accountService.addNewRole("ADMIN");
                accountService.addNewUser("user1","0101","user1@gmail.com","0101");
                accountService.addNewUser("user2","0202","user2@gmail.com","0202");
                accountService.addNewUser("admin3","0303","admin3@gmail.com","0303");
                accountService.addRoleToUdser("user1","USER");
                accountService.addRoleToUdser("user2","USER");
                accountService.addRoleToUdser("admin3","ADMIN");
            };
        }


        @Bean
        public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
        }
    }


