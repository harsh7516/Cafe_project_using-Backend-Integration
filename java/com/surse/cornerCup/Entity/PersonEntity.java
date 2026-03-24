package com.surse.cornerCup.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data



public class PersonEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
    private String address;
    private String country;
    private String city;
    private String message;

}
