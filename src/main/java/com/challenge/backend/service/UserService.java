package com.challenge.backend.service;

import com.challenge.backend.model.User;
import com.challenge.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUser(User user) {
        log.info("Creating new user with email: {}", user.getEmail());

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + user.getEmail());
        }

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserByIdOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public Optional<User> getUserByEmail(String email) {
        log.info("Fetching user with email: {}", email);
        return userRepository.findByEmail(email);
    }

    public User updateUser(Long id, User userUpdate) {
        log.info("Updating user with id: {}", id);

        User existingUser = getUserByIdOrThrow(id);

        if (userUpdate.getName() != null) {
            existingUser.setName(userUpdate.getName());
        }
        if (userUpdate.getEmail() != null
                && !userUpdate.getEmail().equals(existingUser.getEmail())) {
            if (userRepository.findByEmail(userUpdate.getEmail()).isPresent()) {
                throw new IllegalArgumentException(
                        "Email already exists: " + userUpdate.getEmail());
            }
            existingUser.setEmail(userUpdate.getEmail());
        }
        if (userUpdate.getPassword() != null) {
            log.warn("Password update attempted via updateUser() - password will be encrypted");
            existingUser.setPassword(passwordEncoder.encode(userUpdate.getPassword()));
        }

        return userRepository.save(existingUser);
    }

    public User patchUser(Long id, User user) {
        log.info("Patching user with id: {}", id);
        return updateUser(id, user);
    }

    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);

        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found with id: " + id);
        }

        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }

    @Transactional(readOnly = true)
    public long countUsers() {
        return userRepository.count();
    }

    public User changePassword(Long id, String currentPassword, String newPassword) {
        log.info("Changing password for user with id: {}", id);

        User user = getUserByIdOrThrow(id);

        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new IllegalArgumentException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        return userRepository.save(user);
    }

    public User resetPassword(Long id, String newPassword) {
        log.info("Resetting password for user with id: {}", id);

        User user = getUserByIdOrThrow(id);
        user.setPassword(passwordEncoder.encode(newPassword));

        return userRepository.save(user);
    }
}
