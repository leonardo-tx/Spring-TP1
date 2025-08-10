package com.math.api.controller;

import com.math.api.model.MathExpression;
import com.math.api.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sub")
@RequiredArgsConstructor
public class SubtractionController {
    private final CalculatorService calculatorService;

    @GetMapping
    public double calculateGet(@ModelAttribute MathExpression expression) {
        return calculatorService.subtract(expression);
    }

    @PostMapping
    public double calculatePost(@RequestBody MathExpression expression) {
        return calculatorService.subtract(expression);
    }
}
