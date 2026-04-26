package com.teste.itau.repository;

import com.teste.itau.entity.Estatistica;
import com.teste.itau.entity.Transacao;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Repository
public class TransacaoRepository {

    private List<Transacao> transacaos = new ArrayList<>();

    public void salvar(Transacao transacao){
        transacaos.add(transacao);
    }

    public void deletar(){
        transacaos.clear();
    }

    public List<Transacao> listarMenosSegundosAtras(Long segundos){
        OffsetDateTime horarioAtualMenosSegundosAtras = OffsetDateTime.now().minusSeconds(segundos);

        return transacaos
                .stream()
                .filter(transacao ->
                        transacao.getDataHora().compareTo(horarioAtualMenosSegundosAtras) >= 0
                )
                .toList();
    }

    public Long contador(List<Transacao> transacaos){
        return transacaos.stream().count();
    }

    public Optional<BigDecimal> maxima(List<Transacao> transacaos){
        return transacaos.stream().map(Transacao::getValor).max(Comparator.naturalOrder());
    }

    public Optional<BigDecimal> minima(List<Transacao> transacaos){
        return transacaos.stream().map(Transacao::getValor).min(Comparator.naturalOrder());
    }

    public BigDecimal soma(List<Transacao> transacaos){
        return transacaos.stream()
                .map(Transacao::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal media(List<Transacao> transacaos){
        return soma(transacaos).divide(new BigDecimal(contador(transacaos)), BigDecimal.ROUND_HALF_EVEN);
    }
}
