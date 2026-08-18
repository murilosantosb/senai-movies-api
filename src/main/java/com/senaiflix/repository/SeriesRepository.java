package com.senaiflix.repository;

import com.senaiflix.model.Series;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeriesRepository extends JpaRepository<Series, Integer> {

    Page<Series> findByPlataformaContainingIgnoreCase(String plataforma, Pageable pageable);
}
