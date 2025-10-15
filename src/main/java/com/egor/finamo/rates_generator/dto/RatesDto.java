package com.egor.finamo.rates_generator.dto;

import java.util.Set;

public record RatesDto(String baseCode, String name, Set<RateInfo> rates) {}
