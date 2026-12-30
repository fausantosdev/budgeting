package br.com.fausantosdev.budgeting.infrastructure.http.response;

import br.com.fausantosdev.budgeting.application.outputs.TransactionOutput;

public record TransactionResponse(
        String id,
        String description,
        String category,
        double amount
) {
    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(
                output.id(),
                output.description(),
                output.category(),
                output.amount()
        );
    }
}
