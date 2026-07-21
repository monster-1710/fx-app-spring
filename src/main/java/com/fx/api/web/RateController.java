package com.fx.api.web;

import com.fx.api.model.ConversionRequest;
import com.fx.api.model.ConversionResult;
import com.fx.api.model.Rate;
import com.fx.api.service.ConversionService;
import com.fx.api.service.UnknownPairException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * Rates start as a hardcoded list here. Task 5 swaps this lookup for a real
 * RateRepository query against fxdb — nothing else about this controller changes.
 */
@RestController
@RequestMapping("/api")
public class RateController {

    private static final LocalDate SEED_DATE = LocalDate.of(2026, 1, 12);

    private static final List<Rate> RATES = List.of(
            new Rate(1, "EUR", "USD", 1.0818, SEED_DATE),
            new Rate(2, "GBP", "USD", 1.2650, SEED_DATE),
            new Rate(3, "USD", "JPY", 148.50, SEED_DATE));

    private final ConversionService conversionService;

    public RateController(ConversionService conversionService) {
        this.conversionService = conversionService;
    }

    @GetMapping("/rates")
    public List<Rate> listRates() {
        return RATES;
    }

    @GetMapping("/rates/{base}/{quote}")
    public Rate getRate(@PathVariable String base, @PathVariable String quote) {
        return findRate(base, quote);
    }

    @PostMapping("/conversions")
    @ResponseStatus(HttpStatus.CREATED)
    public ConversionResult createConversion(@RequestBody @Valid ConversionRequest request) {
        Rate rate = findRate(request.base(), request.quote());
        return conversionService.convert(rate, request.amount());
    }

    private Rate findRate(String base, String quote) {
        String upperBase = base.toUpperCase();
        String upperQuote = quote.toUpperCase();
        return RATES.stream()
                .filter(r -> r.baseCode().equals(upperBase) && r.quoteCode().equals(upperQuote))
                .findFirst()
                .orElseThrow(() -> new UnknownPairException("unknown pair: " + upperBase + "/" + upperQuote));
    }
}
