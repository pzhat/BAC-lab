package com.example.baclab;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Xóa dữ liệu cũ để tránh lỗi unique constraint
        userRepository.deleteAll();

        // Mật khẩu cho cả 2 user đều là "password"
        userRepository.save(new User(1L, "alice", passwordEncoder.encode("password"), "USER"));
        userRepository.save(new User(2L, "admin", passwordEncoder.encode("password"), "ADMIN"));
    }
}