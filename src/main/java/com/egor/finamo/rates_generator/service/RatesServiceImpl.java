package com.egor.finamo.rates_generator.service;

import com.egor.finamo.rates_generator.dto.RateInfoApiDto;
import com.egor.finamo.rates_generator.dto.RatesApiDto;
import com.egor.finamo.rates_generator.dto.RatesDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class RatesServiceImpl implements RatesService{

    private final RatesInfoProvider fileReader;

    @Override
    public RatesApiDto getRatesForCurrency(String baseCurrencyCode) {
        RatesDto ratesDto = fileReader.getRatesForCurrency(baseCurrencyCode);

        Set<RateInfoApiDto> rates = ratesDto.rates().stream()
                .map(rate -> new RateInfoApiDto(rate.targetCode(),
                        ThreadLocalRandom.current().nextDouble(rate.min(), rate.max())))
                .collect(Collectors.toSet());

        return new RatesApiDto(baseCurrencyCode, ratesDto.name(), rates);

    }

}
