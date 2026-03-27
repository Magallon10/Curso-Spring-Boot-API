package com.icodeap.udemy_apirest_prod.repository;

import com.icodeap.udemy_apirest_prod.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor,Long> {

    Long id(Long id);
}
