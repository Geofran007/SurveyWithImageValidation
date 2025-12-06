/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.service;

import com.gbatallas.encuesta.control.model.Formulario;
import com.gbatallas.encuesta.control.repository.FormularioDao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author gfbat
 */ 
@Service
public class FormularioServiceImpl implements FormularioService {
        
    @Autowired
    private FormularioDao formularioDao;
    @Override
    
    public List<Formulario> findAll() {
        return (List<Formulario>) formularioDao.findAll();
    }

    @Override
    public Formulario findById(Long id) {
            return formularioDao.findById(id).get();
    }

    @Override
    public Formulario save(Formulario formulario) {
        
        if (formulario.getPersonaCollection()!= null){
            formulario.getPersonaCollection()
                    .forEach(persona-> persona.setIdformulario(formulario));
        }
           return formularioDao.save(formulario);
    }

    @Override
    public void delete(Long id) {
        formularioDao.deleteById(id);
    }

    @Override
    public void update(Formulario formulario) {
        formularioDao.save(formulario);
    }
}
