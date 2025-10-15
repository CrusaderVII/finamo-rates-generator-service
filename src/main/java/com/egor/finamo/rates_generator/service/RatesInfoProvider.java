package com.egor.finamo.rates_generator.service;

import com.egor.finamo.rates_generator.dto.RatesDto;

public interface RatesInfoProvider {

    RatesDto getRatesForCurrency(String baseCurrencyCode);
}
