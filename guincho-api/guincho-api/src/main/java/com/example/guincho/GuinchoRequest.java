package com.example.guincho;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GuinchoRequest(
        @NotBlank @Size(max = 10) String placaVeiculo,
        @NotBlank @Size(max = 120) String nomeCliente,
        @NotBlank @Size(max = 20) String foneCelular,
        @NotBlank @Size(max = 200) String endereco,
        @NotBlank @Size(max = 80) String cidade
) {}
