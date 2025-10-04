package com.tecsup.CRUD_SPRING_BOOT.services;

import com.tecsup.CRUD_SPRING_BOOT.model.daos.CursoRepository;
import com.tecsup.CRUD_SPRING_BOOT.model.entities.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository dao;



    @Override
    @Transactional(readOnly = true)
    public List<Curso> findAllCourse() {
        return (List<Curso>) dao.findAll();
    }

    @Override
    @Transactional(readOnly = false)
    public void saveCourse(Curso curso) {
        dao.save(curso);
    }

    @Override
    @Transactional(readOnly = true)
    public Curso findCourseById(Integer id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteCourseById(Integer id) {
        dao.deleteById(id);
    }
}
