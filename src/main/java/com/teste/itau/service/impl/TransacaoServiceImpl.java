package com.teste.itau.service.impl;

import com.teste.itau.dto.TransacaoRequestDto;
import com.teste.itau.mapper.TransacaoMapperImpl;
import com.teste.itau.repository.TransacaoRepository;
import com.teste.itau.service.TransacaoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TransacaoServiceImpl implements TransacaoService {
    private TransacaoRepository transacaoRepository;
    private TransacaoMapperImpl transacaoMapper;

    public void criarTransacao(TransacaoRequestDto transacaoRequestDto){
        transacaoRepository.salvar(transacaoMapper.toTransacao(transacaoRequestDto));
    }

    public void deletarTransacoes(){
        transacaoRepository.deletar();
    }
}
