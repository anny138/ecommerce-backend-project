package com.ananya.ecommerceapp.config;
import com.ananya.ecommerceapp.entity.User;
import com.ananya.ecommerceapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {
    @Bean
    public CommandLineRunner loadData(UserRepository repo,PasswordEncoder encoder){
        return args -> {
            if (repo.findByEmail("admin").isEmpty()) {
                repo.save(new User("Admin","admin",encoder.encode("adminpass"),"ADMIN"));
            }
            if (repo.findByEmail("user").isEmpty()) {
                repo.save(new User("Normal User","user",encoder.encode("userpass"),"CUSTOMER"));
            }
        };
    }
}
