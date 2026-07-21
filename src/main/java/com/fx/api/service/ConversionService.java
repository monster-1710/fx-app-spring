package com.fx.api.service;

import com.fx.api.model.ConversionResult;
import com.fx.api.model.Rate;
import com.fx.api.repo.RateRepository;
import com.fx.core.FeeCalculator;
import org.springframework.stereotype.Service;

/**
 * Looks up the latest rate for a pair via the repo, then applies the retail fee
 * through the Week-1 FeeCalculator — your own TDD-built code charging real fees.
 */
@Service
public class ConversionService {

    private final RateRepository rates;
    private final FeeCalculator feeCalculator;

    public ConversionService(RateRepository rates, FeeCalculator feeCalculator) {
        this.rates = rates;
        this.feeCalculator = feeCalculator;
    }

    public ConversionResult convert(String base, String quote, double amount) {
        Rate rate = rates.findLatestForPair(base, quote)
                .orElseThrow(() -> new UnknownPairException(base + "/" + quote));
        double converted = round2(amount * rate.rate());
        double fee = feeCalculator.feeFor(converted, false);
        double net = round2(converted - fee);
        return new ConversionResult(rate.pair(), amount, rate.rate(), converted, fee, net);
    }

    private static double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
