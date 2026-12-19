package com.desafio.sms_api.infrastructure.repository;

import com.desafio.sms_api.infrastructure.entity.SmsMessage;
import com.desafio.sms_api.infrastructure.enums.SmsStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SmsRepository extends JpaRepository<SmsMessage, Long> {

    List<SmsMessage> findByStatusAndSentAtGreaterThanEqual(SmsStatusEnum status, LocalDateTime dataLimite);
}
