package com.rodrigobsjava.infrastructure.web;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rodrigobsjava.application.SepararNumerosUseCase;
import com.rodrigobsjava.infrastructure.web.dto.NumerosRequest;
import com.rodrigobsjava.infrastructure.web.dto.NumerosResponse;

@WebMvcTest(NumerosController.class)
public class NumerosControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private SepararNumerosUseCase useCase;

	@Autowired
	private ObjectMapper mapper;

	private static final String URI_API = "/api/numeros";

	@Test
	void deveRetornarParesEImpares() throws Exception {
		NumerosRequest request = new NumerosRequest(Arrays.asList(1, 2, 3, 4, 5));
		NumerosResponse response = new NumerosResponse(Arrays.asList(2, 4), Arrays.asList(1, 3, 5));

		when(useCase.executar(request)).thenReturn(response);

		mockMvc.perform(
				post(URI_API).contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(request)))
				.andExpect(status().isOk()).andExpect(jsonPath("$.pares[0]").value(2))
				.andExpect(jsonPath("$.impares[0]").value(1));
	}

	@Test
	void deveRetornarBadRequestQuandoListaForVazia() throws Exception {
		NumerosRequest request = new NumerosRequest(null);

		mockMvc.perform(
				post(URI_API).contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(request)))
				.andExpect(status().isBadRequest());
	}
	
	@Test
	void deveRetornarBadRequestQuandoListaForVazia2() throws Exception {
		NumerosRequest request = new NumerosRequest(Arrays.asList());

		mockMvc.perform(
				post(URI_API).contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(request)))
				.andExpect(status().isBadRequest());
	}
}
