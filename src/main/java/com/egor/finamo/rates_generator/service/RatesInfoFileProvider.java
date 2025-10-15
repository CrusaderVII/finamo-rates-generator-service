package com.egor.finamo.rates_generator.service;

import com.egor.finamo.rates_generator.dto.RatesDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class RatesInfoFileProvider implements RatesInfoProvider {

    @Override
    public RatesDto getRatesForCurrency(String baseCurrencyCode) {
        File file = FileUtils.getFile(getClass().getClassLoader()
                .getResource("rates/"+baseCurrencyCode+"-rates.json")
                .getPath());

        ObjectMapper mapper = new ObjectMapper();

        try {
            return mapper.readValue(FileUtils.readFileToString(file, StandardCharsets.UTF_8), RatesDto.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
