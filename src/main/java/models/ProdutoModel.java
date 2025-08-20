package models;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;
import org.hibernate.validator.constraints.UUID;

@Entity
@Data
@Table(name = "tb_produto")
public class ProdutoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String nome;
    private String descricao;
    private double preco;
}
