package com.gerolamo.fuel.tracker.adapters.out.persistence.user;

import com.gerolamo.fuel.tracker.application.port.out.UserRepositoryPort;
import com.gerolamo.fuel.tracker.domain.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    public UserRepositoryAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    private UserJpaEntity toEntity(User user) {
        UserJpaEntity entity = new UserJpaEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        return entity;
    }

    private User toDomain(UserJpaEntity entity) {
        User user = new User();
        user.setId(entity.getId());
        user.setName(entity.getName());
        user.setEmail(entity.getEmail());
        return user;
    }

    @Override
    public User save(User user) {

        UserJpaEntity entity = toEntity(user);

        UserJpaEntity savedEntity = userJpaRepository.save(entity);

        return toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {

        userJpaRepository.deleteById(id);

    }

    @Override
    public Optional<User> findById(Long id) {

        Optional<UserJpaEntity> entityOpt = userJpaRepository.findById(id);

        if (entityOpt.isPresent()) {
            User user = toDomain(entityOpt.get());
            return Optional.of(user);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public List<User> findAll() {
        List<UserJpaEntity> entities = userJpaRepository.findAll();
        List<User> users = new ArrayList<>();

        for (UserJpaEntity entity : entities) {
            users.add(toDomain(entity));
        }

        return users;
    }
}
