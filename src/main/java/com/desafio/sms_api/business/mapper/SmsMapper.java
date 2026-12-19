package com.desafio.sms_api.business.mapper;

import com.desafio.sms_api.business.dto.in.SmsRequestDTO;
import com.desafio.sms_api.business.dto.out.SmsResponseDTO;
import com.desafio.sms_api.infrastructure.entity.SmsMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SmsMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sentAt", ignore = true)
    SmsMessage toEntity(SmsRequestDTO dto);

    SmsResponseDTO toResponseDTO(SmsMessage entity);

    List<SmsResponseDTO> toResponseDTOList(List<SmsMessage> entities);
}
