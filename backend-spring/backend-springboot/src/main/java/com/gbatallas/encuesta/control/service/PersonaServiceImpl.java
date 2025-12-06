/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.service;

import com.gbatallas.encuesta.control.model.Persona;
import com.gbatallas.encuesta.control.repository.PersonaDao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author gfbat
 */ 
@Service
public class PersonaServiceImpl implements PersonaService {
        
    @Autowired
    private PersonaDao personaDao;
    
    @Override
    public List<Persona> findAll() {
        return (List<Persona>) personaDao.findAll();
    }

    @Override
    public Persona findById(Long id) {
       return personaDao.findById(id).get();
    }

    @Override
    public Persona save(Persona persona) {
           return personaDao.save(persona);
    }

    @Override
    public void delete(Long id) {
        personaDao.deleteById(id);
    }
    
   @Override
    public void update(Persona persona) {
           personaDao.save(persona);
    }

    @Override
    public boolean existeEnFormulario(String identificacion, Long idformulario) {
        return personaDao.existsByIdentificacionAndIdformularioId(identificacion,idformulario );
    }
    

    
}
    