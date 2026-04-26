package com.teste.itau.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Optional;

@AllArgsConstructor
@Getter
public class Estatistica {
    private Long count;
    private BigDecimal sum;
    private BigDecimal avg;
    private Optional<BigDecimal> min;
    private Optional<BigDecimal> max;
}
