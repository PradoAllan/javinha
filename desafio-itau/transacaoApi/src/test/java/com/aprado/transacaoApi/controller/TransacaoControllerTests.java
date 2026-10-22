package com.aprado.transacaoApi.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.junit.jupiter.api.Test;

import com.aprado.transacaoApi.service.TransacaoService;

@WebMvcTest(TransacaoController.class)
public class TransacaoControllerTests {
    
    @Autowired 
    private MockMvc mockMvc;

    @MockitoBean 
    private TransacaoService transacaoServiceMock;

    @Test 
    public void shouldAddNewTransacao() throws Exception {
        String transacao = """
                {"valor": 123.45, "dataHora": "2026-01-01T12:00:00-03:00"}
            """;
        mockMvc.perform(post("/transacao")
                .contentType(MediaType.APPLICATION_JSON)
                .content(transacao))
            .andExpect(status().isCreated());
    }

    @Test 
    public void shouldNotAddTransacaoWithNegativeValue() throws Exception {
        String transacao = """
                {"valor": -42.42, "dataHora": "2026-01-01T12:00:00-03:00"}
            """;
        mockMvc.perform(post("/transacao")
                .contentType(MediaType.APPLICATION_JSON)
                .content(transacao))
            .andExpect(status().is(422));
    }

    @Test 
    public void shouldNotAddTransacaoWithDataHoraInTheFuture() throws Exception {
        String transacao = """
                {"valor": 123.45, "dataHora": "2100-01-01T12:00:00-03:00"}
            """;
        mockMvc.perform(post("/transacao")
                .contentType(MediaType.APPLICATION_JSON)
                .content(transacao))
            .andExpect(status().is(422));
    }

    @Test 
    public void shouldNotAddTransacaoWithWrongJson() throws Exception {
        String transacao = """
                {"value": "abcd", "dataHora": "2026-01-01"}
            """;
        mockMvc.perform(post("/transacao")
                .contentType(MediaType.APPLICATION_JSON)
                .content(transacao))
            .andExpect(status().is(400));
    }
}
