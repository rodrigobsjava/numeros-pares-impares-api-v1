package com.rodrigobsjava.infrastructure.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodrigobsjava.application.SepararNumerosUseCase;
import com.rodrigobsjava.infrastructure.web.dto.NumerosRequest;
import com.rodrigobsjava.infrastructure.web.dto.NumerosResponse;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

/**
 * Controller REST para operações relacionadas à separação de números pares e ímpares.
 */
@RestController
@RequestMapping("/api/numeros")
@Tag(name = "Números", description = "API para separação de números pares e ímpares")
@Validated
public class NumerosController {

	private static final Logger logger = LoggerFactory.getLogger(NumerosController.class);
	private final SepararNumerosUseCase useCase;
	private final Counter requisicoesCounter;

	public NumerosController(SepararNumerosUseCase useCase, MeterRegistry meterRegistry) {
		this.useCase = useCase;
		this.requisicoesCounter = Counter.builder("api.requisicoes")
			.description("Total de requisições recebidas")
			.tag("endpoint", "/api/numeros")
			.register(meterRegistry);
	}

	@PostMapping
	@Operation(
		summary = "Separa números em pares e ímpares",
		description = "Recebe uma lista de números inteiros e retorna duas listas separadas: uma com números pares e outra com números ímpares"
	)
	@ApiResponses(value = {
		@ApiResponse(
			responseCode = "200",
			description = "Separação realizada com sucesso",
			content = @Content(schema = @Schema(implementation = NumerosResponse.class))
		),
		@ApiResponse(
			responseCode = "400",
			description = "Requisição inválida - lista vazia, nula ou excede o tamanho máximo"
		),
		@ApiResponse(
			responseCode = "500",
			description = "Erro interno do servidor"
		)
	})
	public ResponseEntity<NumerosResponse> separar(@Valid @RequestBody NumerosRequest request) {
		requisicoesCounter.increment();
		
		int tamanhoLista = request.numeros() != null ? request.numeros().size() : 0;
		logger.info("Recebida requisição para separar {} números", tamanhoLista);
		
		NumerosResponse response = useCase.executar(request);
		
		logger.info("Separação concluída: {} pares, {} ímpares", 
			response.pares().size(), response.impares().size());
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
