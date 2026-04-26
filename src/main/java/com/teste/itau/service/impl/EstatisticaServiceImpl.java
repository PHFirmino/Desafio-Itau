package com.teste.itau.service.impl;

import com.teste.itau.entity.Estatistica;
import com.teste.itau.entity.Transacao;
import com.teste.itau.repository.TransacaoRepository;
import com.teste.itau.service.EstatisticaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EstatisticaServiceImpl implements EstatisticaService {

    private TransacaoRepository transacaoRepository;
    private final Long SEGUNDOS = 60L;


    @Override
    public Estatistica estatistica() {
        List<Transacao> transacaos = transacaoRepository.listarMenosSegundosAtras(SEGUNDOS);

        if(transacaos.isEmpty()){
            return new Estatistica(0L, BigDecimal.ZERO, BigDecimal.ZERO, Optional.of(BigDecimal.ZERO), Optional.of(BigDecimal.ZERO));
        }

        Long contador = transacaoRepository.contador(transacaos);
        BigDecimal soma = transacaoRepository.soma(transacaos);
        BigDecimal media = transacaoRepository.media(transacaos);
        Optional<BigDecimal> minima = transacaoRepository.minima(transacaos);
        Optional<BigDecimal> maxima = transacaoRepository.maxima(transacaos);

        return new Estatistica(contador, soma, media, minima, maxima);
    }
}