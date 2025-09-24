package br.com.franciscomaath.api_transacao.controller;

// import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.franciscomaath.api_transacao.model.Transacao;
import br.com.franciscomaath.api_transacao.repository.TransacaoRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {
    @Autowired
    private TransacaoRepository transacaoRepository;

    @PostMapping
    private ResponseEntity<Transacao> createTransacao(@Valid @RequestBody Transacao transacao){
        Transacao transacaoSalva = transacaoRepository.save(transacao);
        // URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(transacaoSalva.getId()).toUri();
        return ResponseEntity.status(HttpStatus.CREATED).body(transacaoSalva);
    }

    // TO-DO: @DeleteMapping para zerar o ArrayList DELETE /transacao
    @DeleteMapping
    private ResponseEntity<Void> deleteTransacoes(){
        transacaoRepository.delete();

        return ResponseEntity.ok().build();
    }

    // TO-DO: GET /estatistica
}
