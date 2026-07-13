package com.tunlukhant.adapters.outgoing.repository;

import com.tunlukhant.core.domain.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
interface SpringDataUserRepository extends ReactiveCrudRepository<User, Long> {
    Mono<User> findByPhoneNumber(String phoneNumber);
}
