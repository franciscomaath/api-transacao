package br.com.franciscomaath.api_transacao.validation.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import br.com.franciscomaath.api_transacao.validation.validator.DataNoPassadoValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DataNoPassadoValidator.class)
public @interface DataNoPassado {
    String message() default "A data precisa ser no passado.";

    // Boilerplate padrão da Bean Validation API
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
