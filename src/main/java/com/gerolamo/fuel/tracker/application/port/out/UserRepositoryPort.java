package com.gerolamo.fuel.tracker.application.port.out;

import com.gerolamo.fuel.tracker.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);
    void deleteById(Long id);
    Optional<User> findById(Long id);
    List<User> findAll();
}
