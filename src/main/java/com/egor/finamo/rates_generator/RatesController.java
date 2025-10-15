package com.egor.finamo.rates_generator;

import com.egor.finamo.rates_generator.dto.RatesApiDto;
import com.egor.finamo.rates_generator.service.RatesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("RatesController")
@RequiredArgsConstructor
@RequestMapping("finamo/api/v1/rates")
public class RatesController {

    private final RatesService ratesService;

    @GetMapping("/for")
    public RatesApiDto getRatesForBaseCurrency(@RequestParam String base) {
        return ratesService.getRatesForCurrency(base);
    }
}
