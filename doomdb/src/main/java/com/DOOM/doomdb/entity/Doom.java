package com.DOOM.doomdb.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.List;

@Entity
@Table(name = "doom")
public class Doom{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name cannot be empty!")
    private String name;
    @NotBlank(message = "Email cannot be empty!")
    @Email(message = "Email must be correct like abc@gmail.com!")
    private String email;
    @Min(value = 1, message = "Age must be more than 0!")
    @Max(value = 150, message = "Age cannot be more than 150!")
    private int age;

    @OneToMany(mappedBy = "doom", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Weapon> weapons;
    public List<Weapon> getWeapons(){
        return weapons;
    }
    public void setWeapon(List<Weapon> weapons){
        this.weapons = weapons;
    }

    public Doom(){

    }
    public Doom(Long id, String name, String email, int age){
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
}