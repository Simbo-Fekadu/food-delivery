package et.edu.aau.fooddeliverysystem.controller;

import et.edu.aau.fooddeliverysystem.dto.CustomerRegistrationDTO;
import et.edu.aau.fooddeliverysystem.model.Customer;
import et.edu.aau.fooddeliverysystem.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid CustomerRegistrationDTO dto) {
        // check if email already exists
        if (customerRepository.findByEmail(dto.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", "Email already registered"));
        }

        Customer c = new Customer();
        c.setName(dto.getName());
        c.setEmail(dto.getEmail());
        c.setPassword(passwordEncoder.encode(dto.getPassword()));

        customerRepository.save(c);

        return ResponseEntity.status(201).body(java.util.Map.of("id", c.getId(), "email", c.getEmail()));
    }
}
