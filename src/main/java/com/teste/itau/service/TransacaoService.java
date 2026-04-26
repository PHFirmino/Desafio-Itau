package com.teste.itau.service;

import com.teste.itau.dto.TransacaoRequestDto;

public interface TransacaoService {
    void criarTransacao(TransacaoRequestDto transacaoRequestDto);
    void deletarTransacoes();
}
