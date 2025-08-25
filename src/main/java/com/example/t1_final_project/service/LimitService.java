package com.example.t1_final_project.service;

import com.example.t1_final_project.entity.Limit;
import com.example.t1_final_project.exception.LimitNotFoundException;
import com.example.t1_final_project.dto.LimitDto;
import com.example.t1_final_project.dto.PaymentRequestDto;
import com.example.t1_final_project.exception.NotEnoughLimitException;
import com.example.t1_final_project.mapper.LimitMapper;
import com.example.t1_final_project.repository.LimitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LimitService {

    private final LimitRepository limitRepository;

    public List<LimitDto> findAll() {
        List<Limit> entities = limitRepository.findAll();
        if (entities.isEmpty()) {
            throw new LimitNotFoundException("Limits not found");
        }
        return entities.stream()
                .map(LimitMapper::entityToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public LimitDto pay(PaymentRequestDto paymentRequestDto) {
        Optional<Limit> limitOptional = limitRepository.findByClientId(paymentRequestDto.getClientId());
        if (limitOptional.isEmpty()) {
            Limit newLimit = new Limit();
            newLimit.setClientId(paymentRequestDto.getClientId());
            newLimit.setBalance(BigDecimal.valueOf(10000).subtract(paymentRequestDto.getAmount()));
            return LimitMapper.entityToDto(limitRepository.save(newLimit));
        } else {
            Limit limit = limitOptional.get();
            if (limit.getBalance().compareTo(paymentRequestDto.getAmount()) < 0) {
                throw new NotEnoughLimitException("Not enough money, current limit is " + limit.getBalance());
            }
            limit.setBalance(limit.getBalance().subtract(paymentRequestDto.getAmount()));
            return LimitMapper.entityToDto(limitRepository.save(limit));
        }
    }

    @Transactional
    public void resetBalance() {
        limitRepository.resetBalance();
    }
}
