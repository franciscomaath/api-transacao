package br.com.franciscomaath.api_transacao.repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import br.com.franciscomaath.api_transacao.model.Transacao;

@Repository
public class TransacaoRepository {

    private final Map<Long, Transacao> transacoes = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong();

    public Transacao save(Transacao transacao){
        if(transacao.getId() == null){
            transacao.setId(counter.incrementAndGet());
        }
        transacoes.put(transacao.getId(), transacao);
        return transacao;
    }

    public void delete(){
        transacoes.clear();
    }

}
