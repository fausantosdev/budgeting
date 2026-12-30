package br.com.fausantosdev.budgeting.domain.repositories;

import br.com.fausantosdev.budgeting.domain.entities.Category;
import br.com.fausantosdev.budgeting.domain.entities.Transaction;

import java.util.List;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    List<Transaction> findAllByCategory(Category category);
}
