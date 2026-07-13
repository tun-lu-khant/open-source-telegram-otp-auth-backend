package com.tunlukhant.core.ports.outbound;

import com.tunlukhant.core.domain.User;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {
    Mono<User> findByPhoneNumber(String phoneNumber);
    Mono<User> save(User user);
}
