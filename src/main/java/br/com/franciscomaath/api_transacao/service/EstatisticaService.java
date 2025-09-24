package br.com.franciscomaath.api_transacao.service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.franciscomaath.api_transacao.dto.EstatisticaResponseDTO;
import br.com.franciscomaath.api_transacao.model.Transacao;
import br.com.franciscomaath.api_transacao.repository.TransacaoRepository;

@Service
public class EstatisticaService {
    
    private final TransacaoRepository transacaoRepository;

    public EstatisticaService(TransacaoRepository transacaoRepository){
        this.transacaoRepository = transacaoRepository;
    }

    public EstatisticaResponseDTO calcularEstatisticas(){
        List<Transacao> transacoes = transacaoRepository.findAllLast60Secs();

        DoubleSummaryStatistics stats = transacoes.stream().mapToDouble(Transacao::getValor).summaryStatistics();
        
        return new EstatisticaResponseDTO(
            stats.getCount(), 
            stats.getSum(), 
            stats.getAverage(),
            stats.getMin(), 
            stats.getMax());
    }
    // double count, double sum, double avg, double min, double max)
}
