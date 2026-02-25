package com.talentrox.config;

import com.talentrox.entity.User;
import com.talentrox.entity.Wallet;
import com.talentrox.repository.UserRepository;
import com.talentrox.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private AdminConfig adminConfig;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail(adminConfig.getEmail()).isEmpty()) {
            User admin = User.builder()
                    .fullName(adminConfig.getName())
                    .email(adminConfig.getEmail())
                    .password(passwordEncoder.encode(adminConfig.getPassword()))
                    .role(User.Role.ROLE_ADMIN)
                    .active(true)
                    .build();

            userRepository.save(admin);

            // Every user should have a wallet
            Wallet wallet = Wallet.builder()
                    .user(admin)
                    .balance(BigDecimal.ZERO)
                    .build();
            walletRepository.save(wallet);

            System.out.println("Admin user created: " + adminConfig.getEmail());
        }
    }
}
