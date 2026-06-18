package com.example.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Response {
    private Integer code;
    private String description;
    private String nombreCliente;
    private String evento;
    private Integer cantidad;
    private Double monto;
    private String referenciaPago;
    private String numeroBoleto;
}