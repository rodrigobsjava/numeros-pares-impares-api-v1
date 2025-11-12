package com.rodrigobsjava.infrastructure.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodrigobsjava.application.SepararNumerosUseCase;
import com.rodrigobsjava.infrastructure.web.dto.NumerosRequest;
import com.rodrigobsjava.infrastructure.web.dto.NumerosResponse;

@RestController
@RequestMapping("/api/numeros")
public class NumerosController {

	private final SepararNumerosUseCase useCase;

	public NumerosController(SepararNumerosUseCase useCase) {
		this.useCase = useCase;
	}

	@PostMapping
	public ResponseEntity<?> separar(@RequestBody NumerosRequest request) {
		if (request.numeros() == null || request.numeros().isEmpty()) {
			return ResponseEntity.badRequest().body("A lista de números não pode estar vazia.");
		}
		
		NumerosResponse response = useCase.executar(request);
		return ResponseEntity.ok(response);
	}
}
