package com.rodrigobsjava.infrastructure.web.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para requisição de separação de números.
 */
public record NumerosRequest(
	@NotNull(message = "A lista de números não pode ser nula")
	@NotEmpty(message = "A lista de números não pode estar vazia")
	@Size(max = 10000, message = "A lista não pode conter mais de 10000 números")
	List<Integer> numeros
) {}
