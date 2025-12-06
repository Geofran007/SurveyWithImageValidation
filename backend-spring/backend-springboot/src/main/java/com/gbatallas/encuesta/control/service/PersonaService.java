/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.service;

import com.gbatallas.encuesta.control.model.Persona;
import com.gbatallas.encuesta.control.repository.PersonaDao;
import java.util.List;

/**
 *
 * @author gfbat
 */ 
public interface PersonaService {
        public List<Persona> findAll();
    
    public Persona findById(Long id);
    
    public Persona save(Persona persona);
    
    public void delete(Long id);
    
    public void update(Persona persona);
    
    public boolean existeEnFormulario(String identificacion, Long idformulario);
    
}
