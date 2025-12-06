/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.repository;

import com.gbatallas.encuesta.control.model.Persona;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author gfbat
 */
public interface PersonaDao extends CrudRepository<Persona, Object>{
    
    boolean existsByIdentificacionAndIdformularioId(String identificacion, Long idFormulario);
}
