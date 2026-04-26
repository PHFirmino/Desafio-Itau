package com.teste.itau.controller;

import com.teste.itau.entity.Estatistica;
import com.teste.itau.service.EstatisticaService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/estatistica")
@AllArgsConstructor
public class EstatisticaController {

    private EstatisticaService estatisticaService;

    @GetMapping
    public ResponseEntity<Estatistica> estatistica(){
        Estatistica estatistica = estatisticaService.estatistica();
        return ResponseEntity.status(HttpStatus.OK).body(estatistica);
    }
}
