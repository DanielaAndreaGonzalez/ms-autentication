package co.com.crediya.autentication.usecase.registeruser;

import co.com.crediya.autentication.model.user.User;
import co.com.crediya.autentication.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class RegisterUserUseCase {
    private final UserRepository repository;

    public Mono<User> apply(User u){
        validateRules(u);
        return repository.existsByEmail(u.getEmail())
                .flatMap(exists -> exists
                        ? Mono.error(new RuntimeException("EMAIL_DUPLICATED"))
                        : repository.save(assignDefaults(u)));
    }

    private void validateRules(User u){
        Objects.requireNonNull(u.getFirstName(),  "firstName required");
        Objects.requireNonNull(u.getLastName(), "lastName required");
        Objects.requireNonNull(u.getEmail(),    "email required");
        Objects.requireNonNull(u.getBaseSalary(), "baseSalary required");
        BigDecimal s = u.getBaseSalary();
        if (s.compareTo(BigDecimal.ZERO) < 0 || s.compareTo(new BigDecimal("15000000")) > 0)
            throw new IllegalArgumentException("baseSalary out of range [0..15000000]");
    }

    private User assignDefaults(User u){
        if (u.getUserId() == null) u.setUserId(UUID.randomUUID());
        if (u.getRoleId() == null)     u.setRoleId("SOL"); // default role
        return u;
    }
}
