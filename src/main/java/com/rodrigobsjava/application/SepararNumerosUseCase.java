package com.rodrigobsjava.application;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.rodrigobsjava.domain.SeparadorService;
import com.rodrigobsjava.infrastructure.web.dto.NumerosRequest;
import com.rodrigobsjava.infrastructure.web.dto.NumerosResponse;

@Service
public class SepararNumerosUseCase {
	private final SeparadorService service;

	public SepararNumerosUseCase(SeparadorService service) {
		this.service = service;
	}
	
	public NumerosResponse executar(NumerosRequest request) {
		List<Integer> numeros = request.numeros();
		Map<String, List<Integer>> resultado = service.separar(numeros);
		return new NumerosResponse(resultado.get("pares"), resultado.get("impares"));
	}

}
