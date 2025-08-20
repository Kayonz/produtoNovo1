package repository;


import models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProdutoRepository extends
        JpaRepository<ProdutoModel, UUID> {


    void deleteById(UUID id);

    Optional<Object> findById(org.hibernate.validator.constraints.UUID id);

    void deleteById(org.hibernate.validator.constraints.UUID id);
}
