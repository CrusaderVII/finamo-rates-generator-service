package com.egor.finamo.rates_generator.dto;

import lombok.Builder;

import java.util.Set;

@Builder
public record RatesApiDto(String code, String name, Set<RateInfoApiDto> rates) {
}
