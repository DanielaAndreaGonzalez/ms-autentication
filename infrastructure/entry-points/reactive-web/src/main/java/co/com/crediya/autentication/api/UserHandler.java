package co.com.crediya.autentication.api;

import co.com.crediya.autentication.api.dto.UserCreateRequest;
import co.com.crediya.autentication.api.dto.UserResponse;
import co.com.crediya.autentication.api.util.RequestValidator;
import co.com.crediya.autentication.model.user.User;
import co.com.crediya.autentication.usecase.registeruser.RegisterUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;

@Component
@RequiredArgsConstructor
public class UserHandler {
    private final RegisterUserUseCase useCase;
    private final RequestValidator validator;

    public Mono<ServerResponse> create(ServerRequest req){
        System.out.println("Ingresa");
        return req.bodyToMono(UserCreateRequest.class)
                .flatMap(validator::validate)
                .map(this::toDomain)
                .flatMap(useCase::apply)
                .flatMap(u -> ServerResponse
                        .created(URI.create("/api/v1/users/" + u.getUserId()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(toResponse(u)))
                .onErrorResume(e -> {
                    String msg = e.getMessage()!=null? e.getMessage() : "error";
                    if ("EMAIL_DUPLICATED".equals(msg))
                        return ServerResponse.status(409).contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(err("email already registered"));
                    if (e instanceof IllegalArgumentException)
                        return ServerResponse.badRequest().contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(err(msg));
                    return ServerResponse.status(500).contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(err("internal error"));
                });
    }

    private User toDomain(UserCreateRequest r){
        return User.builder()
                .firstName(r.firstName())
                .lastName(r.lastName())
                .email(r.email())
                .identityDocument(r.identityDocument())
                .phone(r.phone())
                .baseSalary(r.baseSalary())
                .build();
    }

    private UserResponse toResponse(User u){
        return new UserResponse(
                u.getUserId(), u.getFirstName(), u.getLastName(),
                u.getEmail(), u.getBaseSalary(), u.getRoleId()
        );
    }

    private static java.util.Map<String,String> err(String m){
        return java.util.Map.of("error", m);
    }
}
