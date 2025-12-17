package com.example.calculator.calculateModule;

import java.util.List;

public interface ExpressionParser {
    double parseAndCalculate(String excerpt);
    boolean validTokens(List<Object> term);
    double calculatingTheResult(List<Object> term);
}
