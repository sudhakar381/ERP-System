package com.example.ERP.J_Security.Config;

import com.example.ERP.J_Security.Security.Role;
import com.example.ERP.J_Security.User.Model.User;
import com.example.ERP.J_Security.User.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadUsers(UserRepository repo,
                                PasswordEncoder encoder) {

        return args -> {

            if (repo.count() > 0) return;

            repo.save(User.builder()
                    .username("admin")
                    .password(encoder.encode("admin123"))
                    .role(Role.ROLE_ADMIN)
                    .fullName("System Admin")
                    .build());

            repo.save(User.builder()
                    .username("warehouse")
                    .password(encoder.encode("wh123"))
                    .role(Role.ROLE_WAREHOUSE)
                    .fullName("Warehouse Manager")
                    .build());

            repo.save(User.builder()
                    .username("support")
                    .password(encoder.encode("sup123"))
                    .role(Role.ROLE_SUPPORT)
                    .fullName("Support Agent")
                    .build());

            repo.save(User.builder()
                    .username("customer")
                    .password(encoder.encode("cust123"))
                    .role(Role.ROLE_CUSTOMER)
                    .fullName("Customer User")
                    .build());
        };
    }
}
