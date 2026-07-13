package com.tunlukhant.adapters.incoming.dto;

import com.tunlukhant.core.domain.ChannelType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpRequestDto {
    private String phoneNumber;

    private ChannelType channel;

    private String telegramChatId;
}
