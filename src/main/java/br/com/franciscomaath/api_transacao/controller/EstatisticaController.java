package br.com.franciscomaath.api_transacao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.franciscomaath.api_transacao.dto.EstatisticaResponseDTO;
import br.com.franciscomaath.api_transacao.service.EstatisticaService;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {
    
    private final EstatisticaService estatisticaService;

    public EstatisticaController(EstatisticaService estatisticaService){
        this.estatisticaService = estatisticaService;
    }

    // TODO: Estatisticas precisam ser nos ULTIMOS 60 SEGUNDOS!
    @GetMapping
    public ResponseEntity<EstatisticaResponseDTO> getEstatisticas(){
        EstatisticaResponseDTO stats = this.estatisticaService.calcularEstatisticas();

        return ResponseEntity.ok(stats);
    }

}
