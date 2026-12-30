package br.com.fausantosdev.budgeting.application.usecases;

import br.com.fausantosdev.budgeting.application.inputs.PersistTransactionInput;
import br.com.fausantosdev.budgeting.application.outputs.TransactionOutput;
import br.com.fausantosdev.budgeting.domain.entities.Transaction;
import br.com.fausantosdev.budgeting.domain.repositories.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {
        var transaction = new Transaction(
                input.description(),
                input.amount(),
                input.category()
        );

        var newTransaction =  this.transactionRepository.save(transaction);

        return TransactionOutput.from(newTransaction);
    }
}
