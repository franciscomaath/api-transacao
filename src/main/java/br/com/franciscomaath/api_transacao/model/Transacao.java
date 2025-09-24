package br.com.franciscomaath.api_transacao.model;

import java.time.OffsetDateTime;
import java.util.Objects;

import br.com.franciscomaath.api_transacao.validation.annotation.DataNoPassado;
import jakarta.validation.constraints.*;

// import jakarta.validation.constraints.NotNull;
// import jakarta.validation.constraints.Positive;

public class Transacao {
    
    // private Long id;

    @NotNull(message = "O valor não pode ser nulo.")
    @Positive(message = "O valor não pode ser negativo.")
    private Double valor;

    @NotNull(message = "A data não pode ser nula.")
    @DataNoPassado
    private OffsetDateTime dataHora;

    public Transacao(){}

    // public Transacao(Long id, Double valor, OffsetDateTime dataHora){
    public Transacao(Double valor, OffsetDateTime dataHora){
        // this.id = id;
        this.valor = valor;
        this.dataHora = dataHora;
    }
    
    // public Long getId() {
    //     return id;
    // }

    // public void setId(Long id) {
    //     this.id = id;
    // }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Transacao transacao = (Transacao) o;
        return Double.compare(transacao.valor, valor) == 0 && Objects.equals(dataHora, transacao.dataHora);
    }

    // @Override
    // public String to

    // @Override
    // public int HashCode() {
    //     return Objects.hash(id, valor, dataHora);
    // }
}
