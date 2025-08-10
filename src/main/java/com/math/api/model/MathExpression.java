package com.math.api.model;

import lombok.Getter;

@Getter
public class MathExpression {
    private final double a;
    private final double b;

    public MathExpression(double a, double b) {
        this.a = a;
        this.b = b;
    }
}
