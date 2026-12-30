package br.com.fausantosdev.budgeting.infrastructure.persistence.repositories;

import br.com.fausantosdev.budgeting.domain.entities.Category;
import br.com.fausantosdev.budgeting.infrastructure.persistence.entities.TransactionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionEntityRepository extends CrudRepository<TransactionEntity, UUID> {
    List<TransactionEntity> findAllByCategory(Category category);
}
