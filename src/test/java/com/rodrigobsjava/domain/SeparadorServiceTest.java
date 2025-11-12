package com.rodrigobsjava.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



public class SeparadorServiceTest {

	private SeparadorService service;

	@BeforeEach
	void setup() {
		service = new SeparadorService();
	}

	@Test
	void deveSepararNumerosParesEImpares() {
		List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
		Map<String, List<Integer>> resultado = service.separar(numeros);

		assertEquals(Arrays.asList(2, 4), resultado.get("pares"));
		assertEquals(Arrays.asList(1, 3, 5), resultado.get("impares"));

	}

	@Test
	void deveRetornarListasVaziasQuandoListaForVazia() {
		List<Integer> numeros = List.of();
		Map<String, List<Integer>> resultado = service.separar(numeros);
		
		assertEquals(List.of(), resultado.get("pares"));
		assertEquals(List.of(), resultado.get("impares"));
	}
	
    @Test
    void deveIgnorarNullsNaLista() {
    	List<Integer> numeros = Arrays.asList(1, null, 2, null, 3);
    	Map<String, List<Integer>> resultado = service.separar(numeros);
    	
    	assertEquals(Arrays.asList(2), resultado.get("pares"));
    	assertEquals(Arrays.asList(1, 3), resultado.get("impares"));
    }
}
