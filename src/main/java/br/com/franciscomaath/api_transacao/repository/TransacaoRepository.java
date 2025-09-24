package br.com.franciscomaath.api_transacao.repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
// import java.util.Map;
// import java.util.concurrent.ConcurrentHashMap;
// import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import br.com.franciscomaath.api_transacao.model.Transacao;

@Repository
public class TransacaoRepository {

    // private final Map<Long, Transacao> transacoes = new ConcurrentHashMap<>();
    private final List<Transacao> transacoes = new ArrayList<>();
    // private final AtomicLong counter = new AtomicLong();

    public Transacao save(Transacao transacao){
        transacoes.add(transacao);
        return transacao;
    }

    public List<Transacao> delete(){
        transacoes.clear();
        return transacoes;
    }

    public List<Transacao> findAll(){
        return transacoes;
    }

    public List<Transacao> findAllLast60Secs(){
        List<Transacao> transacoes_rec = new ArrayList<>();

        OffsetDateTime odt = OffsetDateTime.now().minusMinutes(1);

        for(Transacao t : transacoes){
            if(t.getDataHora().compareTo(odt) >= 0){
                transacoes_rec.add(t);
            }
        }

        return transacoes_rec;
    }

}
