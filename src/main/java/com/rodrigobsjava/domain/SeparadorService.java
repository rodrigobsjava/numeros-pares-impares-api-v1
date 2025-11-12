package com.rodrigobsjava.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class SeparadorService {
	public Map<String, List<Integer>> separar(List<Integer> numeros) {
		Map<String, List<Integer>> resultado = new HashMap<>();

		List<Integer> pares = new ArrayList<>();
		List<Integer> impares = new ArrayList<>();

		if (numeros == null || numeros.isEmpty()) {
			resultado.put("pares", pares);
			resultado.put("impares", impares);
			return resultado;
		}

		for (Integer n : numeros) {
			if (n == null) {
				continue;
			}
			if (n % 2 == 0) {
				pares.add(n);
			} else {
				impares.add(n);
			}
		}

		resultado.put("pares", pares);
		resultado.put("impares", impares);

		return resultado;
	}
}
