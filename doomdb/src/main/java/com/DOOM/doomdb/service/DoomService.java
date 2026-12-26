package com.DOOM.doomdb.service;

import com.DOOM.doomdb.entity.Weapon;
import com.DOOM.doomdb.entity.Doom;
import com.DOOM.doomdb.repository.DoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoomService{
    @Autowired
    DoomRepository doomRepository;

    public List<Doom> save(List<Doom> doom){
        for(Doom d : doom){
            if(d.getWeapons() != null){
                for(Weapon w : d.getWeapons()) {
                    w.setDoom(d);
                }
            }
        }
        return doomRepository.saveAll(doom);
    }
    public List<Doom> getAllDoom(){
        return doomRepository.findAll();
    }
    public Doom getDoomById(Long id){
        return doomRepository.findById(id).orElseThrow();
    }
    public Doom getByName(String name){
        return doomRepository.findByName(name);
    }
    public List<Doom> saveAllDoom(List<Doom> doom){
        return doomRepository.saveAll(doom);
    }
    public Doom updateDoom(Long id, Doom doom){
        Doom old = doomRepository.findById(id).orElseThrow();
        old.setName(doom.getName());
        old.setEmail(doom.getEmail());
        old.setAge(doom.getAge());
        return doomRepository.save(old);
    }
    public void deleteDoom(Long id){
        doomRepository.deleteById(id);
    }

}