package com.relatosdepapel.comms.service;

import com.relatosdepapel.comms.client.GeminiClient;
import org.springframework.stereotype.Service;

@Service
public class SupportAgentService {

    private final GeminiClient geminiClient;
    private final ProductKnowledgeService productKnowledgeService;

    public SupportAgentService(GeminiClient geminiClient, ProductKnowledgeService productKnowledgeService) {
        this.geminiClient = geminiClient;
        this.productKnowledgeService = productKnowledgeService;
    }

    public String answer(String message) {
        String context = productKnowledgeService.currentCatalogueContext();
        String aiAnswer = geminiClient.generateAnswer(message, context);
        if (aiAnswer != null && !aiAnswer.isBlank()) {
            return aiAnswer.trim();
        }
        return fallbackAnswer(message);
    }

    private String fallbackAnswer(String message) {
        String normalized = message == null ? "" : message.toLowerCase();
        if (normalized.contains("envio") || normalized.contains("entrega")) {
            return "El envio es gratis para pedidos superiores a 25 EUR. Para importes menores se aplica el coste mostrado en checkout.";
        }
        if (normalized.contains("pedido") || normalized.contains("compra")) {
            return "Puedes revisar tus pedidos desde Mi Perfil. Cuando se confirma una compra tambien se envia una notificacion por correo.";
        }
        if (normalized.contains("stock") || normalized.contains("disponible")) {
            return "La disponibilidad se valida al confirmar el pedido. Si un libro no tiene stock, el sistema rechazara esa linea antes de cobrar.";
        }
        return "Puedo ayudarte con catalogo, disponibilidad, pedidos y envios. Cuentame que libro o pedido quieres revisar.";
    }
}
