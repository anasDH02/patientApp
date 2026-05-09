package com.oracle.patientapp.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author {ANAS DR}
 **/


@Entity
@Table(name="PATIENTS")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotEmpty
    @Size(min = 4,max = 40)
    private String nom;

    @NotEmpty
    @Size(min = 4,max = 40)
    private String prenom;

    @DateTimeFormat(pattern = "yyyy-mm-dd")
    private Date dateNaissance;

    private boolean malade;

    @DecimalMax("100")
    private int score;


}
