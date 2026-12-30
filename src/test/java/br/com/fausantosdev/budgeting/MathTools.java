package br.com.fausantosdev.budgeting;

import org.springframework.ai.tool.annotation.Tool;

public class MathTools {
    @Tool(description = "Soma dois números inteiros")
    public int sum(int a, int b) {
        return a + b;
    }

    @Tool(description = "Subtrai dois números inteiros")
    public int diff(int a, int b) {
        return a - b;
    }
}
