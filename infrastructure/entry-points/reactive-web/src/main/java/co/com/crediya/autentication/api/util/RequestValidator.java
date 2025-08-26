package co.com.crediya.autentication.api.util;

import jakarta.validation.Validator;
import jakarta.validation.ConstraintViolation;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class RequestValidator {
    private final Validator validator;
    public RequestValidator(Validator validator){ this.validator = validator; }

    public <T> Mono<T> validate(T body){
        Set<ConstraintViolation<T>> errors = validator.validate(body);
        if(!errors.isEmpty()){
            String msg = errors.stream().map(v -> v.getPropertyPath()+": "+v.getMessage())
                    .collect(Collectors.joining("; "));
            return Mono.error(new IllegalArgumentException(msg));
        }
        return Mono.just(body);
    }
}
