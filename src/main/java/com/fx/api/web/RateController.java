package com.fx.api.web;

import com.fx.api.model.ConversionRequest;
import com.fx.api.model.ConversionResult;
import com.fx.api.model.Rate;
import com.fx.api.repo.RateRepository;
import com.fx.api.service.ConversionService;
import com.fx.api.service.UnknownPairException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Rates are looked up from fx_rate via RateRepository — the controller's shape didn't
 * change from Task 4, only what it delegates to.
 */
@RestController
@RequestMapping("/api")
public class RateController {

    private final RateRepository rates;
    private final ConversionService conversionService;

    public RateController(RateRepository rates, ConversionService conversionService) {
        this.rates = rates;
        this.conversionService = conversionService;
    }

    @GetMapping("/rates")
    public List<Rate> listRates() {
        return rates.findLatest();
    }

    @GetMapping("/rates/{base}/{quote}")
    public Rate getRate(@PathVariable String base, @PathVariable String quote) {
        String upperBase = base.toUpperCase();
        String upperQuote = quote.toUpperCase();
        return rates.findLatestForPair(upperBase, upperQuote)
                .orElseThrow(() -> new UnknownPairException(upperBase + "/" + upperQuote));
    }

    @PostMapping("/conversions")
    @ResponseStatus(HttpStatus.CREATED)
    public ConversionResult createConversion(@RequestBody @Valid ConversionRequest request) {
        return conversionService.convert(request.base(), request.quote(), request.amount());
    }
}
