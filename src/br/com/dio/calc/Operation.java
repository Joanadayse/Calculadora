package br.com.dio.calc;

import java.util.Arrays;

public enum Operation {
    SUM("Soma", n -> Arrays.stream(n).sum()),

    SUBTRACTION("Subtração", n -> Arrays.stream(n).reduce((a, b) -> a - b).orElse(0)),

    MULTIPLICATION("Multiplicação", n -> Arrays.stream(n).reduce((a, b) -> a * b).orElse(1)),

    DIVISION("Divisão", n -> Arrays.stream(n).reduce((a, b) -> {
        if (b == 0) throw new ArithmeticException("Divisão por zero não permitida");
        return a / b;
    }).orElse(1)),

    AVERAGE("Média", n -> (long) Arrays.stream(n).average().orElse(0)),

    POWER("Potência", n -> {
        if (n.length < 2) throw new IllegalArgumentException("Informe base e expoente (ex: 2,3)");
        return (long) Math.pow(n[0], n[1]);
    });

    private final String description;
    private final Calc operationCallback;

    Operation(final String description, final Calc operationCallback) {
        this.description = description;
        this.operationCallback = operationCallback;
    }

    public Calc getOperationCallback() {
        return operationCallback;
    }

    public String getDescription() {
        return description;
    }
}