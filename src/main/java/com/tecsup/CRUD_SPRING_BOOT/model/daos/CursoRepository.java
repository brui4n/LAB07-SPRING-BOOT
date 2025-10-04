package com.tecsup.CRUD_SPRING_BOOT.model.daos;

import com.tecsup.CRUD_SPRING_BOOT.model.entities.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoRepository extends CrudRepository<Curso, Integer> {



}
