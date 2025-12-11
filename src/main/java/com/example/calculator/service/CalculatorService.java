package com.example.calculator.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    private final int SCALE = 10;

    public BigDecimal Add(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }

    public BigDecimal Sub(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }

    public BigDecimal Mul(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }

    public BigDecimal Div(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("No se puede dividir entre 0");
        }
        return a.divide(b, SCALE, RoundingMode.HALF_UP);
    }

    public BigDecimal Power(BigDecimal a, BigDecimal b) {
        return a.pow(b.intValue());
    }

    public BigDecimal Sqrt(BigDecimal a) {
        return a.pow(1 / 2);
    }
}
