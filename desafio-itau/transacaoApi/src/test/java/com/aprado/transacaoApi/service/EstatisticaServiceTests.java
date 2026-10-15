// package com.aprado.transacaoApi.service;

// import org.springframework.boot.test.context.SpringBootTest;

// import com.aprado.transacaoApi.repository.TransacaoRepository;
// import com.aprado.transacaoApi.service.EstatisticaService;
// import com.aprado.transacaoApi.dto.EstatisticaDTO;

// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.junit.jupiter.MockitoExtension;

// import static org.assertj.core.api.Assertions.assertThat;

// // @SpringBootTest 
// @ExtendWith(MockitoExtension.class)
// public class EstatisticaServiceTests {
    
//     @Mock 
//     private TransacaoRepository transacaoRepository;

//     @InjectMocks 
//     private EstatisticaService estatisticaService;

//     @Test 
//     public void shouldReturnAllZeroStatistics() {
//         EstatisticaDTO result = estatisticaService.getStatistics();
//         EstatisticaDTO expectedResult = new EstatisticaDTO(0L, 0.0, 0.0, 0.0, 0.0);

//         assertThat(result).isEqualTo(expectedResult);
//     }

//     // @Test
//     // public void shouldReturnCorrectStatistics() {
//     //     EstatisticaDTO result = estatisticaService.getStatistics();
//     // }
// }
