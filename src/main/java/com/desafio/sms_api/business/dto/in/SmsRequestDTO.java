package com.desafio.sms_api.business.dto.in;

import com.desafio.sms_api.infrastructure.enums.SmsStatusEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class SmsRequestDTO {

    @NotBlank(message = "O número de telefone é obrigatório")
    private String phoneNumber;

    @NotNull(message = "O status é obrigatório (ENVIADO, RECEBIDO ou ERRO_DE_ENVIO)")
    private SmsStatusEnum status;
}
