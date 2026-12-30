package br.com.fausantosdev.budgeting.infrastructure.persistence.repositories;

import br.com.fausantosdev.budgeting.domain.entities.Category;
import br.com.fausantosdev.budgeting.domain.entities.Transaction;
import br.com.fausantosdev.budgeting.domain.repositories.TransactionRepository;
import br.com.fausantosdev.budgeting.infrastructure.persistence.entities.TransactionEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaTransactionRepository implements TransactionRepository {
    private final TransactionEntityRepository transactionEntityRepository;

    public JpaTransactionRepository(TransactionEntityRepository transactionEntityRepository){
        this.transactionEntityRepository = transactionEntityRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TransactionEntity.from(transaction);

        return transactionEntityRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        var transactions = transactionEntityRepository.findAllByCategory(category);

        return transactions.stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}
