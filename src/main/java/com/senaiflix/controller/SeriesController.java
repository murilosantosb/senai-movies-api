package com.senaiflix.controller;

import com.senaiflix.model.Series;
import com.senaiflix.repository.SeriesRepository;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/series")
public class SeriesController {

    @Autowired
    private SeriesRepository seriesRepository;

    @GetMapping()
    public Page<Series> listar(
            @RequestParam(required = false) String plataforma,
            @PageableDefault(size = 10, sort = "titulo", direction = Sort.Direction.ASC)
            @ParameterObject Pageable pageable
    ) {

        if (plataforma != null && !plataforma.isBlank()) {
            return seriesRepository.findByPlataformaContainingIgnoreCase(plataforma, pageable);
        }

        return seriesRepository.findAll(pageable);
    }
}
