package com.example.service;

import org.springframework.stereotype.Service;

import com.example.BoletoDao;
import com.example.dto.Boleto;

@Service
public class BoletoService {

    private final BoletoDao boletoDao;

    public BoletoService(BoletoDao boletoDao) {
        this.boletoDao = boletoDao;
    }

    public String registrarBoleto(Boleto boleto) {
        // Simulamos un número de boleto único
        String numeroBoleto = "BOL-" + System.currentTimeMillis();
        boletoDao.save(boleto, numeroBoleto);
        return numeroBoleto;
    }
}