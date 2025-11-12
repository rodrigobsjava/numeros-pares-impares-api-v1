package com.rodrigobsjava.infrastructure.web.dto;

import java.util.List;

public record NumerosResponse(List<Integer> pares, List<Integer> impares) {}
