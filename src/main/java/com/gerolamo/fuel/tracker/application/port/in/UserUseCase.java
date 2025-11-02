package com.gerolamo.fuel.tracker.application.port.in;

import com.gerolamo.fuel.tracker.domain.model.User;

import java.util.List;

public interface UserUseCase {
    User create(User user);
    User update(Long id, User user);
    void delete(Long id);
    User findById(Long id);
    List<User> findAll();
}
