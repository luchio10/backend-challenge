package com.challenge.backend.util;

import com.challenge.backend.model.User;
import com.challenge.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class PasswordMigration {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner migratePasswords() {
        return args -> {
            List<User> users = userRepository.findAll();

            log.info("Starting password migration for {} users...", users.size());

            for (User user : users) {
                if (!user.getPassword().startsWith("$2a$") && !user.getPassword().startsWith("$2b$")
                        && !user.getPassword().startsWith("$2y$")) {

                    String originalPassword = user.getPassword();

                    user.setPassword(passwordEncoder.encode(originalPassword));
                    userRepository.save(user);

                    log.info("Migrated password for user: {} (email: {})", user.getName(),
                            user.getEmail());
                } else {
                    log.info("Password already encrypted for user: {} (email: {})", user.getName(),
                            user.getEmail());
                }
            }

            log.info("Password migration completed!");
        };
    }
}
