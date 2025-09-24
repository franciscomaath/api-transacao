package br.com.franciscomaath.api_transacao.repository;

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

}
