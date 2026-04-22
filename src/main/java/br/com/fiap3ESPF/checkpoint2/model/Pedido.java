package br.com.fiap3ESPF.checkpoint2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do cliente é obrigatório")
    @Column(nullable = false)
    private String clienteNome;

    @Column(nullable = false)
    private LocalDate dataPedido;

    @PositiveOrZero(message = "Valor total não pode ser negativo")
    @Column(nullable = false)
    private double valorTotal;

    @PrePersist
    public void prePersist() {
        this.dataPedido = LocalDate.now();
    }
}