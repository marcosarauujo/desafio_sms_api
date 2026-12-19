package com.desafio.sms_api.business.dto.in;

import com.desafio.sms_api.infrastructure.enums.SmsStatusEnum;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class AtualizarStatusRequestDTO {

    @NotNull(message = "O novo status é obrigatório")
    private SmsStatusEnum status;
}
