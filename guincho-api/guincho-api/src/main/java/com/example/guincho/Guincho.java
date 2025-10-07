package com.example.guincho;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "solicitacao")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Guincho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 10)
    @Column(nullable = false, length = 10)
    private String placaVeiculo;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String nomeCliente;

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String foneCelular;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String endereco;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String cidade;
}
