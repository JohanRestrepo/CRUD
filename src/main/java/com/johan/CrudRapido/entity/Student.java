package com.johan.CrudRapido.entity;


import jakarta.persistence.*;
import lombok.Data;

@Data //evita el uso de get y sets
@Entity
@Table(name = "tbl_student")//crea la tabla con nombre especifico
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;
    private String firstName;
    private String lastName;
    @Column(name = "email_adress", unique = true, nullable = false)
    private String email;

}
