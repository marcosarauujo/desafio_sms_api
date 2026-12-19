package com.desafio.sms_api.controller;

import com.desafio.sms_api.business.SmsService;
import com.desafio.sms_api.business.dto.in.AtualizarStatusRequestDTO;
import com.desafio.sms_api.business.dto.in.SmsRequestDTO;
import com.desafio.sms_api.business.dto.out.SmsResponseDTO;
import com.desafio.sms_api.infrastructure.enums.SmsStatusEnum;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sms")
@RequiredArgsConstructor
public class SmsController {

    private final SmsService smsService;

    @PostMapping
    public ResponseEntity<SmsResponseDTO> registrarSms (@RequestBody @Valid SmsRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(smsService.registrarSms(dto)
        );
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<SmsResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarStatusRequestDTO dto) {
        return ResponseEntity.ok(smsService.atualizaStatus(id, dto));
    }
    @GetMapping("/relatorio")
    public ResponseEntity<List<SmsResponseDTO>> gerarRelatorioUltimas24Horas(
            @RequestParam SmsStatusEnum status) {
        return ResponseEntity.ok(smsService.gerarRelatorioUltimas24Horas(status));
    }
}
