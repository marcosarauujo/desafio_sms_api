package com.desafio.sms_api.business.dto.out;

import com.desafio.sms_api.infrastructure.enums.SmsStatusEnum;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class SmsResponseDTO {

    private Long id;
    private String phoneNumber;
    private SmsStatusEnum status;
    private LocalDateTime sentAt;
}
