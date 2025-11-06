package com.example.mycalculator;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public final class MathEval {
    private MathEval() {}

    public static String eval(String expr) {
        try {
            Expression exp = new ExpressionBuilder(expr).build();
            double result = exp.evaluate();
            return Double.toString(result);
        } catch (Exception ex) {
            return "Error";
        }
    }
}
