package com.tunlukhant.adapters.outgoing.repository;

import com.tunlukhant.core.domain.User;
import com.tunlukhant.core.ports.outbound.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.reactivestreams.Publisher;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class R2dbcUserRepositoryAdapter implements UserRepositoryPort {

    private final SpringDataUserRepository repository;

    @Override
    public Mono<User> findByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumber(phoneNumber);
    }

    @Override
    public Mono<User> save(User user) {
        return repository.save(user);
    }
}
