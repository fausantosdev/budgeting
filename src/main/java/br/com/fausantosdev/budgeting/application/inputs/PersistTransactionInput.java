package br.com.fausantosdev.budgeting.application.inputs;

import br.com.fausantosdev.budgeting.domain.entities.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record PersistTransactionInput(
        @ToolParam(description = "Descrição do gasto") String description,
        @ToolParam(description = "Valor do gasto(em centavos)") long amount,
        @ToolParam(description = "Categoria da transação") Category category
) {
}
