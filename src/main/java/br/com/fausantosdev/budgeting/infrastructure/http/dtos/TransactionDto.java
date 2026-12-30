package br.com.fausantosdev.budgeting.infrastructure.http.dtos;

import br.com.fausantosdev.budgeting.application.inputs.PersistTransactionInput;
import br.com.fausantosdev.budgeting.domain.entities.Category;

public record TransactionDto(
        String description,
        Category category,
        long amount
) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(
                description,
                amount,
                category
        );
    }
}
