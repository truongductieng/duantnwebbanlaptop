package com.ductieng.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.core.annotation.Order;

import com.ductieng.model.User;
import com.ductieng.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;

@Component
@Order
public class AdminDataInitializer implements CommandLineRunner {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AdminDataInitializer(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Tạo tài khoản admin dev nếu chưa tồn tại — CHỈ dùng trong môi trường dev/local.
        String adminName = "Tadmin";
        if (userRepo.existsByUsernameIgnoreCase(adminName)) {
            return;
        }

        User admin = new User();
        admin.setUsername(adminName);
        admin.setEmail("tadmin@local");
        admin.setPhone("0000000000");
        admin.setFullName("Tadmin");
        admin.setRole("ROLE_ADMIN");
        admin.setEnabled(true);
        admin.setLocked(false);
        // Mật khẩu mặc định cho dev: 123 (bcrypt)
        admin.setPassword(passwordEncoder.encode("123"));

        userRepo.save(admin);
        System.out.println("AdminDataInitializer: created user Tadmin (dev)");
    }
}
