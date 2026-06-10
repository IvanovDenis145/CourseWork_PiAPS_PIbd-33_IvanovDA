package org.example.Service;

import org.example.Entities.UserEntity;
import org.example.Entities.Types.*;
import org.example.Error.AlreadyExistsException;
import org.example.Error.NotFoundException;
import org.example.Repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public UserEntity getEntity(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(UserEntity.class, id));
    }

    @Transactional(readOnly = true)
    public UserEntity getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException(UserEntity.class, username));
    }

    @Transactional(readOnly = true)
    public UserEntity getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException(UserEntity.class, email));
    }

    @Transactional(readOnly = true)
    public List<UserEntity> getAll() {
        return userRepository.findAll();
    }

    @Transactional
    public UserEntity create(String username, String email, String password, Role role) {
        log.info("Создание пользователя: {} (email: {}, роль: {})", username, email, role);
        if (userRepository.existsByUsername(username)) {
            throw new AlreadyExistsException(UserEntity.class, username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new AlreadyExistsException(UserEntity.class, email);
        }
        UserEntity user = new UserEntity(username, email, passwordEncoder.encode(password), role);
        log.info("Пользователь создан с ID: {}", user.getId());
        return userRepository.save(user);
    }

    @Transactional
    public UserEntity update(UUID id, String username, String email, Role role, boolean enabled) {
        log.info("Обновление пользователя ID: {} (новое имя: {}, email: {}, роль: {}, активен: {})",
                id, username, email, role, enabled);
        UserEntity user = getEntity(id);
        if (!user.getUsername().equals(username) && userRepository.existsByUsername(username)) {
            throw new AlreadyExistsException(UserEntity.class, username);
        }
        if (!user.getEmail().equals(email) && userRepository.existsByEmail(email)) {
            throw new AlreadyExistsException(UserEntity.class, email);
        }
        user.setUsername(username);
        user.setEmail(email);
        user.setRole(role);
        user.setEnabled(enabled);
        log.info("Пользователь ID {} обновлён", id);
        return userRepository.save(user);
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление пользователя ID: {}", id);
        userRepository.delete(getEntity(id));
        log.info("Пользователь ID {} удалён", id);
    }

    @Transactional
    public void changePassword(UUID id, String newPassword) {
        UserEntity user = getEntity(id);
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}