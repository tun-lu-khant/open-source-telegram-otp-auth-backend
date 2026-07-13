package com.tunlukhant.adapters.outgoing.notification;

import com.tunlukhant.core.domain.ChannelType;
import com.tunlukhant.core.ports.outbound.NotificationPort;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class NotificationAdapterRouter implements NotificationPort {

    private final WebClient webClient;

    @Value("${telegram.bot.token}") private String telegramToken;
    @Value("${viber.auth.token}") private String viberToken;
    @Value("${viber.bot.sender-name:AhaungZayAuth}") private String viberSenderName;

    public NotificationAdapterRouter(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    @Override
    public Mono<Void> sendOtpNotification(ChannelType channel, String targetAddress, String otpCode) {
        if (channel == ChannelType.TELEGRAM) {
            return sendTelegram(targetAddress, otpCode);
        } else if (channel == ChannelType.VIBER) {
            return sendViber(targetAddress, otpCode);
        }
        return Mono.error(new IllegalArgumentException("Unsupported messaging gateway endpoint channel configuration mapping setup."));
    }

    private Mono<Void> sendTelegram(String chatId, String code) {
        String url = "https://api.telegram.org/bot" + telegramToken + "/sendMessage";
        String txt = "*AhaungZay Notification* \n\nCode: `" + code + "`\nValid for 5 minutes.";

        TelegramPayload body = new TelegramPayload(chatId, txt, "Markdown");
        return webClient.post().uri(url).bodyValue(body).retrieve().bodyToMono(String.class).then();
    }

    // Since this is not open source, i'll neglect it.
    private Mono<Void> sendViber(String receiverProfileId, String code) {
        String url = "https://chatapi.viber.com/pa/send_message";
        String txt = "AhaungZay Verification: Your security authorization transaction sequence code is: " + code;

        ViberPayload body = new ViberPayload(receiverProfileId, "text", txt, new ViberSender(viberSenderName));
        return webClient.post()
                .uri(url)
                .header("X-Viber-Auth-Token", viberToken)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .then();
    }

    @Data static class TelegramPayload { private final String chat_id; private final String text; private final String parse_mode; }
    @Data static class ViberSender { private final String name; }
    @Data static class ViberPayload { private final String receiver; private final String type; private final String text; private final ViberSender sender; }
}
