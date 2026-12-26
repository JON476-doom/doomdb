package com.DOOM.doomdb.repository;


import com.DOOM.doomdb.entity.Doom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoomRepository extends JpaRepository<Doom, Long>{
    Doom findByName(String name);
    Doom findByEmail(String email);

}