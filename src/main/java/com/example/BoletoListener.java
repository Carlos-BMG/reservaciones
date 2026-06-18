package com.example;

import com.example.dto.Boleto;
import com.example.dto.Response;
import com.example.service.BoletoService;
import com.google.gson.Gson;

import jakarta.jms.Message;
import jakarta.jms.TextMessage;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class BoletoListener {

    private final JmsSender jmsSender;
    private final BoletoService boletoService;
    private final Gson gson = new Gson();

    public BoletoListener(JmsSender jmsSender, BoletoService boletoService) {
        this.jmsSender = jmsSender;
        this.boletoService = boletoService;
    }

    @JmsListener(destination = "reservaciones.in")
    public void onBoleto(Message message) {
        try {
            TextMessage txtMsg = (TextMessage) message;
            Boleto boleto = gson.fromJson(txtMsg.getText(), Boleto.class);//como le pasa el boleto a la clase BoletoDao

            // registra el boleto y obtiene numero
            String numeroBoleto = boletoService.registrarBoleto(boleto);

            // respuesta exitosa
            Response response = new Response(
                0,
                "Boleto reservado exitosamente",
                boleto.getNombreCliente(),
                boleto.getEvento(),
                boleto.getCantidad(),
                boleto.getMonto(),
                boleto.getReferenciaPago(),
                numeroBoleto
            );
            jmsSender.sendMessage("reservaciones.out", gson.toJson(response), null);

        } catch (Exception e) {
            e.printStackTrace();
            Response response = new Response(
                -1, "Error reservando boleto",
                null, null, null, null, null, null
            );
            jmsSender.sendMessage("reservaciones.out", gson.toJson(response), null);
        }
    }
}