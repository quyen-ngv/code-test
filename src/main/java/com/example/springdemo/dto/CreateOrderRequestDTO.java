package com.example.springdemo.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequestDTO {
    private Long userId;
    private List<Long> productIds;
    private List<Integer> quantities;
}