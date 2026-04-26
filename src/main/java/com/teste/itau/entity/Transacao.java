package com.teste.itau.entity;

import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class Transacao {
    private BigDecimal valor;
    private OffsetDateTime dataHora;
}
