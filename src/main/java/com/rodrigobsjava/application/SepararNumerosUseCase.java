package com.rodrigobsjava.application;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.rodrigobsjava.domain.SeparadorService;
import com.rodrigobsjava.infrastructure.web.dto.NumerosRequest;
import com.rodrigobsjava.infrastructure.web.dto.NumerosResponse;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;

/**
 * Caso de uso para separação de números pares e ímpares.
 * Inclui métricas e logging para monitoramento.
 */
@Service
public class SepararNumerosUseCase {
	
	private static final Logger logger = LoggerFactory.getLogger(SepararNumerosUseCase.class);
	private final SeparadorService service;
	private final Counter numerosProcessadosCounter;
	private final Timer processamentoTimer;

	public SepararNumerosUseCase(SeparadorService service, MeterRegistry meterRegistry) {
		this.service = service;
		this.numerosProcessadosCounter = Counter.builder("numeros.processados")
			.description("Total de números processados")
			.register(meterRegistry);
		this.processamentoTimer = Timer.builder("numeros.tempo.processamento")
			.description("Tempo de processamento")
			.register(meterRegistry);
	}
	
	public NumerosResponse executar(NumerosRequest request) {
		logger.debug("Iniciando separação de números");
		
		return processamentoTimer.record(() -> {
			List<Integer> numeros = request.numeros();
			Map<String, List<Integer>> resultado = service.separar(numeros);
			
			// Registra métricas
			int totalNumeros = numeros != null ? numeros.size() : 0;
			numerosProcessadosCounter.increment(totalNumeros);
			
			logger.debug("Separação concluída: {} números processados", totalNumeros);
			
			return new NumerosResponse(resultado.get("pares"), resultado.get("impares"));
		});
	}
}
