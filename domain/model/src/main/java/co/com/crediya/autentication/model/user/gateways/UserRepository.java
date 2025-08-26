package co.com.crediya.autentication.model.user.gateways;

import co.com.crediya.autentication.model.user.User;
import reactor.core.publisher.Mono;

public interface UserRepository {
    Mono<User> save(User u);
    Mono<Boolean> existsByEmail(String email);
}
