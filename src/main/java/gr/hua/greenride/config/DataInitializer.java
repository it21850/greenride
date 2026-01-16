package gr.hua.greenride.config;

import gr.hua.greenride.model.User;
import gr.hua.greenride.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        final String demoPassword = "password";

        userRepository.findByUsername("driver1").orElseGet(() -> {
            User u = new User();
            u.setUsername("driver1");
            u.setPassword(passwordEncoder.encode(demoPassword));
            u.setFullName("Demo Driver");
            u.setEmail("driver1@example.com");
            u.setRole(User.Role.ADMIN);
            return userRepository.save(u);
        });

        userRepository.findByUsername("passenger1").orElseGet(() -> {
            User u = new User();
            u.setUsername("passenger1");
            u.setPassword(passwordEncoder.encode(demoPassword));
            u.setFullName("Demo Passenger");
            u.setEmail("passenger1@example.com");
            u.setRole(User.Role.USER);
            return userRepository.save(u);
        });
    }
}
