package com.DOOM.doomdb.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Weapon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String weaponName;
    private int damage;

    @ManyToOne
    @JoinColumn(name = "doom_id")
    @JsonBackReference
    private Doom doom;

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getWeaponName(){
        return weaponName;
    }
    public void setWeaponName(String weaponName){
        this.weaponName = weaponName;
    }
    public int getDamage(){
        return damage;
    }
    public void setDamage(int damage){
        this.damage = damage;
    }
    public Doom getDoom(){
        return doom;
    }
    public void setDoom(Doom doom){
        this.doom=doom;
    }
}
