package com.fx.api.service;

import com.fx.api.model.ConversionResult;
import com.fx.api.model.Rate;
import com.fx.core.FeeCalculator;
import org.springframework.stereotype.Service;

/**
 * Applies the retail fee (via the Week-1 FeeCalculator) to a rate lookup. The rate
 * itself is looked up elsewhere (a hardcoded list today, com.fx.api.repo.RateRepository
 * from Task 5 on) — this class only knows how to turn a Rate + amount into a result.
 */
@Service
public class ConversionService {

    private final FeeCalculator feeCalculator;

    public ConversionService(FeeCalculator feeCalculator) {
        this.feeCalculator = feeCalculator;
    }

    public ConversionResult convert(Rate rate, double amount) {
        double converted = round2(amount * rate.rate());
        double fee = feeCalculator.feeFor(converted, false);
        double net = round2(converted - fee);
        return new ConversionResult(rate.pair(), amount, rate.rate(), converted, fee, net);
    }

    private static double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
