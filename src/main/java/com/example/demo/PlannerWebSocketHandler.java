package com.example.demo;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class PlannerWebSocketHandler extends TextWebSocketHandler {
    private final PlannerService plannerService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void handleTextMessage(@NonNull WebSocketSession session , TextMessage message) throws Exception {
        String payload = message.getPayload();

        System.out.println("==== BACKEND RECEIVED DATA THROUGH WEBSOCKET: " +  payload);

        WebSocketMessageDto incoming = objectMapper.readValue(payload , WebSocketMessageDto.class);

        if("PROCESS_SPEECH".equals(incoming.getType())) {
            WebSocketMessageDto statusMsg = new WebSocketMessageDto("PROCESSING" , "Processing..." , null);
            session.sendMessage(new TextMessage(objectMapper.writeValueAsString(statusMsg)));

            SmartTaskResponseDto taskDto = plannerService.processSmartTask(incoming.getText());

            WebSocketMessageDto responseMsg = new WebSocketMessageDto("PROCESSED_DATA" , null , taskDto);
            session.sendMessage(new TextMessage(objectMapper.writeValueAsString(responseMsg)));
        }
        else if("SAVE_TASK".equals(incoming.getType())) {

            if(incoming.getTaskData() != null) {
                plannerService.saveSmartTask(incoming.getTaskData());

                WebSocketMessageDto saveMsg = new WebSocketMessageDto("SAVED_SUCCESS" , "Tasks saved to database" , null);
                session.sendMessage(new TextMessage(objectMapper.writeValueAsString(saveMsg)));
            }
        }
    }
}
