package com.DOOM.doomdb.controller;

import com.DOOM.doomdb.entity.Doom;
import com.DOOM.doomdb.service.DoomService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/doom")
@Validated
public class DoomController{
    private final DoomService doomService;
    public DoomController(DoomService doomService){
        this.doomService = doomService;
    }
    @GetMapping
    public List<Doom> getAllDoom(){
        return doomService.getAllDoom();
    }
    @GetMapping("/{id}")
    public Doom getDoomById(@PathVariable Long id){
        return doomService.getDoomById(id);
    }
    @PostMapping
    public List<Doom> save(@Valid @RequestBody List<@Valid Doom> doom){
        return doomService.saveAllDoom(doom);
    }
    @PutMapping("/{id}")
    public Doom updateDoom(@PathVariable Long id, @RequestBody Doom doom){
        return doomService.updateDoom(id, doom);
    }
    @DeleteMapping("/{id}")
    public void deleteDoom(@PathVariable Long id){
        doomService.deleteDoom(id);
    }
}
