/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.controller;

import com.gbatallas.encuesta.control.model.Persona;
import com.gbatallas.encuesta.control.service.PersonaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author gfbat
 */
@RestController
@RequestMapping("/persona")
public class PersonaController {
    
    @Autowired
    private PersonaService personaService;
    
    @GetMapping("/get")
    public List<Persona> index(){
        return personaService.findAll();
    }

    @GetMapping("/get/{id}")
    public Persona show(@PathVariable long id){
        return personaService.findById(id);
    }
    
    @PostMapping("/post")
    @ResponseStatus(HttpStatus.CREATED)
    public Persona create(@RequestBody Persona cuenta){
        return personaService.save(cuenta);
    }
    
    @PutMapping("/put")
    public void update(@RequestBody Persona cuenta){
        personaService.update(cuenta);
    }
    
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        personaService.delete(id);
    }
    
    
}
