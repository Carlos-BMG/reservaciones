package com.example.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Boleto {
    private String nombreCliente;
    private String evento;
    private Integer cantidad;
    private Double monto;
    private String referenciaPago;
}