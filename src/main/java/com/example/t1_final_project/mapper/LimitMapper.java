package com.example.t1_final_project.mapper;

import com.example.t1_final_project.dto.LimitDto;
import com.example.t1_final_project.entity.Limit;

public class LimitMapper {

    public static LimitDto entityToDto(Limit limit) {
        LimitDto limitDto = new LimitDto();
        limitDto.setId(limit.getId());
        limitDto.setClientId(limit.getClientId());
        limitDto.setBalance(limit.getBalance());
        return limitDto;
    }

    public static Limit dtoToEntity(LimitDto limitDto) {
        Limit limit = new Limit();
        limit.setId(limitDto.getId());
        limit.setClientId(limitDto.getClientId());
        limit.setBalance(limitDto.getBalance());
        return limit;
    }
}
