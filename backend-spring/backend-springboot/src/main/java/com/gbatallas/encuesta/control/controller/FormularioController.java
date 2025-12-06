/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.controller;

import com.gbatallas.encuesta.control.model.Formulario;
import com.gbatallas.encuesta.control.service.FormularioService;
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
@RequestMapping("/formulario")
public class FormularioController {
    
    @Autowired
    private FormularioService formularioService;
    
    @GetMapping("/get")
    public List<Formulario> index(){
        return formularioService.findAll();
    }

    @GetMapping("/get/{id}")
    public Formulario show(@PathVariable long id){
        return formularioService.findById(id);
    }
    
    @PostMapping("/post")
    @ResponseStatus(HttpStatus.CREATED)
    public Formulario create(@RequestBody Formulario formulario){
        return formularioService.save(formulario);
    }
    
    @PutMapping("/put")
    public void update(@RequestBody Formulario formulario){
        formularioService.update(formulario);
    }
    
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        formularioService.delete(id);
    }
    
    
}
