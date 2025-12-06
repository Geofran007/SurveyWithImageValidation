/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.service;

import com.gbatallas.encuesta.control.model.Formulario;
import com.gbatallas.encuesta.control.repository.FormularioDao;
import java.util.List;

/**
 *
 * @author gfbat
 */ 
public interface FormularioService {
        public List<Formulario> findAll();
    
    public Formulario findById(Long id);
    
    public Formulario save(Formulario formulario);
    
    public void delete(Long id);
    
    public void update(Formulario formulario);

    
}
