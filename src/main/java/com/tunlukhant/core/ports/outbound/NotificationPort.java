package com.tunlukhant.core.ports.outbound;

import com.tunlukhant.core.domain.ChannelType;
import reactor.core.publisher.Mono;

public interface NotificationPort {
    Mono<Void> sendOtpNotification(ChannelType channel, String telegramChatId, String otpCode);
}
