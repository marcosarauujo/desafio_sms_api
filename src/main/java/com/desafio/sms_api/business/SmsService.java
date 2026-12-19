package com.desafio.sms_api.business;

import com.desafio.sms_api.business.dto.in.AtualizarStatusRequestDTO;
import com.desafio.sms_api.business.dto.in.SmsRequestDTO;
import com.desafio.sms_api.business.dto.out.SmsResponseDTO;
import com.desafio.sms_api.business.mapper.SmsMapper;
import com.desafio.sms_api.infrastructure.entity.SmsMessage;
import com.desafio.sms_api.infrastructure.enums.SmsStatusEnum;
import com.desafio.sms_api.infrastructure.exceptions.RecursoNaoEncontradoException;
import com.desafio.sms_api.infrastructure.repository.SmsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmsService {

    private final SmsRepository smsRepository;
    private final SmsMapper smsMapper;

    public SmsResponseDTO registrarSms(SmsRequestDTO dto) {
        SmsMessage entity = smsMapper.toEntity(dto);
        return smsMapper.toResponseDTO(smsRepository.save(entity)
        );
    }

    public SmsResponseDTO atualizaStatus(Long id, AtualizarStatusRequestDTO dto) {
        SmsMessage entity = smsRepository.findById(id).orElseThrow(() ->
                new RecursoNaoEncontradoException("Mensagem SMS não encontrada com id: " + id)
        );
        entity.setStatus(dto.getStatus());
        return smsMapper.toResponseDTO(smsRepository.save(entity)
        );
    }

    public List<SmsResponseDTO> gerarRelatorioUltimas24Horas(SmsStatusEnum status) {
        LocalDateTime ultimas24Horas = LocalDateTime.now().minusHours(24);
        return smsMapper.toResponseDTOList(
                smsRepository.findByStatusAndSentAtGreaterThanEqual(status, ultimas24Horas)
        );
    }
}
