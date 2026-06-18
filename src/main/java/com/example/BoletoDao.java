package com.example;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.dto.Boleto;

@Repository
public class BoletoDao {

    private final JdbcTemplate jdbcTemplate;

    public BoletoDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Boleto boleto, String numeroBoleto) {
        String sql = "INSERT INTO boletos (nombre_cliente, evento, cantidad, monto, referencia_pago, numero_boleto) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
            boleto.getNombreCliente(),
            boleto.getEvento(),
            boleto.getCantidad(),
            boleto.getMonto(),
            boleto.getReferenciaPago(),
            numeroBoleto
        );
    }
}