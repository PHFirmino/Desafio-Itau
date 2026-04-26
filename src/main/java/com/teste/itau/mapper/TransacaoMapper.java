package com.teste.itau.mapper;

import com.teste.itau.dto.TransacaoRequestDto;
import com.teste.itau.entity.Transacao;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransacaoMapper {
    @Mapping(target = "valor", source = "valor")
    @Mapping(target = "dataHora", source = "dataHora")
    Transacao toTransacao(TransacaoRequestDto transacaoRequestDto);
}
