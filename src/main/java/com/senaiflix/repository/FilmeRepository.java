package com.senaiflix.repository;

import com.senaiflix.model.Filme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {

    Page<Filme> findByGeneroContainingIgnoreCase(String genero, Pageable pageable);
}
