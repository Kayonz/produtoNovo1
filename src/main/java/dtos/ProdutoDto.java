package service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProdutoDto {
    @NotBlank(message = "O nome é obrigatório")
    private String nome;
    private String descricao;
    @NotNull(message = "o Preço é obrigatório")
    @Min(value = 1, message = "O Preço deve ser maior que zero")
    private double preco;
}
