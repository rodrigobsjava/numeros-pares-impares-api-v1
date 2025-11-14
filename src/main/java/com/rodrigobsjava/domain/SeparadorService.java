package com.rodrigobsjava.domain;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

/**
 * Serviço de domínio responsável por separar números em pares e ímpares.
 * Utiliza Stream API para melhor performance e código mais funcional.
 */
@Service
public class SeparadorService {
	
	/**
	 * Separa uma lista de números em pares e ímpares.
	 * Otimizado para processar em uma única passada pela lista.
	 * 
	 * @param numeros Lista de números a serem separados
	 * @return Map contendo listas de números pares e ímpares
	 */
	public Map<String, List<Integer>> separar(List<Integer> numeros) {
		if (numeros == null || numeros.isEmpty()) {
			return Map.of(
				"pares", Collections.emptyList(),
				"impares", Collections.emptyList()
			);
		}

		// Processa em uma única passada usando partitioningBy para melhor performance
		Map<Boolean, List<Integer>> particionado = numeros.stream()
			.filter(n -> n != null)
			.collect(Collectors.partitioningBy(n -> n % 2 == 0));

		return Map.of(
			"pares", particionado.getOrDefault(true, Collections.emptyList()),
			"impares", particionado.getOrDefault(false, Collections.emptyList())
		);
	}
}
