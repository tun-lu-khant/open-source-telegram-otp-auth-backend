package com.tunlukhant.adapters.incoming.rest;

import com.tunlukhant.adapters.incoming.dto.OtpRequestDto;
import com.tunlukhant.core.domain.ChannelType;
import com.tunlukhant.core.ports.inbound.AuthService;
import com.tunlukhant.core.ports.outbound.OtpRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;

@RestController
@RequestMapping("/api/v1/telegram")
@RequiredArgsConstructor
public class TelegramWebhookController {

    private final AuthService authService;

    @PostMapping("/webhook")
    public Mono<ResponseEntity<Void>> handleWebhook(@RequestBody JsonNode update) {
        // 🛠️ Global Debug Tracker: This will print out ANY event Telegram sends you
        System.out.println("====== INCOMING TELEGRAM WEBHOOK ======");
        System.out.println(update.toPrettyString());
        System.out.println("=======================================");

        JsonNode messageNode = update.path("message");
        if (messageNode.isMissingNode()) {
            return Mono.just(ResponseEntity.ok().build());
        }

        long chatId = messageNode.path("chat").path("id").asLong();
        String text = messageNode.path("text").asText("").trim();

        // Robust matching: Check if it starts with /start or contains a phone parameter
        if (text.startsWith("/start ") && text.length() > 7) {
            String phoneNumber = text.substring(7).trim();
            System.out.println("🎯 MATCH FOUND! Linking Phone: [" + phoneNumber + "] to Chat ID: [" + chatId + "]");

            OtpRequestDto dto = OtpRequestDto.builder()
                    .phoneNumber(phoneNumber)
                    .telegramChatId(chatId+"")
                    .channel(ChannelType.TELEGRAM)
                    .build();

            return authService.requestOtp(dto).then(Mono.just(ResponseEntity.ok().build()));

        } else if (text.equalsIgnoreCase("/start")) {
            System.out.println("⚠️ User sent a bare /start command without a phone parameter deep-link sequence.");
        }

        return Mono.just(ResponseEntity.ok().build());
    }
}