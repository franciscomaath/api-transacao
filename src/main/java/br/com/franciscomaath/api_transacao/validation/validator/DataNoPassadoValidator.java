package br.com.franciscomaath.api_transacao.validation.validator;

import java.time.OffsetDateTime;

import br.com.franciscomaath.api_transacao.validation.annotation.DataNoPassado;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DataNoPassadoValidator implements ConstraintValidator<DataNoPassado, OffsetDateTime> {
    
    @Override
    public boolean isValid(OffsetDateTime dataHora, ConstraintValidatorContext context){
        if(dataHora == null){
            return false;
        }
        OffsetDateTime odt = OffsetDateTime.now();

        if(odt.compareTo(dataHora) >= 0) return true;

        return false;
    }

}
