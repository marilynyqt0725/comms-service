package com.relatosdepapel.comms.service;

import com.relatosdepapel.comms.dto.BookDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductKnowledgeService {

    private final RestTemplate restTemplate;

    public ProductKnowledgeService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String currentCatalogueContext() {
        try {
            ResponseEntity<List<BookDto>> response = restTemplate.exchange(
                    "http://catalogue-service/books?visible=true",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<>() {
                    }
            );

            List<BookDto> books = response.getBody();
            if (books == null || books.isEmpty()) {
                return fallbackContext();
            }
            return books.stream()
                    .limit(12)
                    .map(book -> "- " + book.title() + " de " + book.author()
                            + " | categoria: " + book.category()
                            + " | precio: " + book.price()
                            + " | stock: " + book.stock())
                    .collect(Collectors.joining("\n"));
        } catch (Exception ignored) {
            return fallbackContext();
        }
    }

    private String fallbackContext() {
        return """
                - Relatos de Papel vende novelas, fantasia, thriller, clasicos y divulgacion.
                - El envio es gratis para pedidos superiores a 25 EUR.
                - Los pedidos confirmados se notifican por correo y por WebSocket.
                - Si el usuario pregunta por disponibilidad, recomienda revisar el catalogo actualizado.
                """;
    }
}
