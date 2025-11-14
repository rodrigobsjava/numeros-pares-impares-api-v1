package com.rodrigobsjava.infrastructure.web.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para resposta da separação de números.
 */
@Schema(description = "Resposta contendo números separados em pares e ímpares")
public record NumerosResponse(
	@Schema(description = "Lista de números pares", example = "[2, 4, 6]")
	List<Integer> pares,
	
	@Schema(description = "Lista de números ímpares", example = "[1, 3, 5]")
	List<Integer> impares
) {}
