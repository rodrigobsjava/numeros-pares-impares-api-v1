package com.rodrigobsjava.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.rodrigobsjava.domain.SeparadorService;
import com.rodrigobsjava.infrastructure.web.dto.NumerosRequest;
import com.rodrigobsjava.infrastructure.web.dto.NumerosResponse;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;

public class SepararNumerosUseCaseTest {

	@Mock
	private SeparadorService service;
	
	private MeterRegistry meterRegistry;

	private SepararNumerosUseCase useCase;

	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);
		meterRegistry = new SimpleMeterRegistry();
		useCase = new SepararNumerosUseCase(service, meterRegistry);
	}

	@Test
	void deveRetornarListaDeParesEImpares() {
		List<Integer> entrada = Arrays.asList(1, 2, 3, 4, 5);
		NumerosRequest request = new NumerosRequest(entrada);

		Map<String, List<Integer>> mockResultado = new HashMap<>();
		mockResultado.put("pares", Arrays.asList(2, 4));
		mockResultado.put("impares", Arrays.asList(1, 3, 5));
		
        when(service.separar(entrada)).thenReturn(mockResultado);

        NumerosResponse response = useCase.executar(request);

        assertEquals(Arrays.asList(2, 4), response.pares());
        assertEquals(Arrays.asList(1, 3, 5), response.impares());
	}

}
