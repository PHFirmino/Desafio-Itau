package com.teste.itau.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class TransacaoRequestDto {

    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0", message = "O valor deve ser 0(zero) ou maior que 0(zero)")
    private BigDecimal valor;

    @NotNull(message = "Data Hora é obrigatório")
    @PastOrPresent(message = "Data Hora não pode estar no futuro")
    private OffsetDateTime dataHora;
}
