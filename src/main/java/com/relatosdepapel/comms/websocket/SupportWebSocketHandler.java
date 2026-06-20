package com.relatosdepapel.comms.websocket;

import com.relatosdepapel.comms.service.SupportAgentService;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class SupportWebSocketHandler extends TextWebSocketHandler {

    private final SupportAgentService supportAgentService;

    public SupportWebSocketHandler(SupportAgentService supportAgentService) {
        this.supportAgentService = supportAgentService;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        session.sendMessage(new TextMessage("Hola, soy el asistente de Relatos de Papel. En que puedo ayudarte?"));
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String answer = supportAgentService.answer(message.getPayload());
        session.sendMessage(new TextMessage(answer));
    }
}
