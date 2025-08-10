package com.math.api.service;

import com.math.api.model.MathExpression;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public double add(MathExpression expression) {
        return expression.getA() + expression.getB();
    }

    public double subtract(MathExpression expression) {
        return expression.getA() - expression.getB();
    }

    public double multiply(MathExpression expression) {
        return expression.getA() * expression.getB();
    }

    public double divide(MathExpression expression) {
        return expression.getA() / expression.getB();
    }

    public double exponentialize(MathExpression expression) {
        return Math.pow(expression.getA(), expression.getB());
    }
}
