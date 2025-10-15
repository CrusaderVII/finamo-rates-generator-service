package com.egor.finamo.rates_generator.service;

import com.egor.finamo.rates_generator.dto.RatesApiDto;

public interface RatesService {

    RatesApiDto getRatesForCurrency(String baseCurrencyCode);
}
