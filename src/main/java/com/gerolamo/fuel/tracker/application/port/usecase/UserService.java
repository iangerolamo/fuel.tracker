package com.gerolamo.fuel.tracker.application.port.usecase;

import com.gerolamo.fuel.tracker.application.port.in.UserUseCase;
import com.gerolamo.fuel.tracker.application.port.out.UserRepositoryPort;
import com.gerolamo.fuel.tracker.domain.exception.UserNotFoundException;
import com.gerolamo.fuel.tracker.domain.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserUseCase {

  private final UserRepositoryPort userRepository;

  public UserService(UserRepositoryPort userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public User create(User user) {
    return userRepository.save(user);
  }

  @Override
  public User update(Long id, User user) {
    User existing = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));

    existing.setName(user.getName());
    existing.setEmail(user.getEmail());

    return userRepository.save(existing);
  }

  @Override
  public void delete(Long id) {
    if (userRepository.findById(id).isEmpty()) {
      throw new UserNotFoundException(id);
    }
    userRepository.deleteById(id);
  }

  @Override
  public User findById(Long id) {
    return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
  }

  @Override
  public List<User> findAll() {
    return userRepository.findAll();
  }
}
