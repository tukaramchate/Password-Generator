package com.password.generator;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/password")
public class PasswordController {

    private final com.password.generator.PasswordGeneratorService passwordService;

    public PasswordController(PasswordGeneratorService passwordService) {
        this.passwordService = passwordService;
    }

    @GetMapping("/generate")
    public String generatePassword(
            @RequestParam(defaultValue = "12") int length,
            @RequestParam(defaultValue = "true") boolean lower,
            @RequestParam(defaultValue = "true") boolean upper,
            @RequestParam(defaultValue = "true") boolean digits,
            @RequestParam(defaultValue = "false") boolean symbols) {
        return passwordService.generate(length, lower, upper, digits, symbols);
    }

    @GetMapping("/generate-many")
    public Map<String, List<String>> generateManyPasswords(
            @RequestParam(defaultValue = "5") int count,
            @RequestParam(defaultValue = "12") int length,
            @RequestParam(defaultValue = "true") boolean lower,
            @RequestParam(defaultValue = "true") boolean upper,
            @RequestParam(defaultValue = "true") boolean digits,
            @RequestParam(defaultValue = "false") boolean symbols) {

        List<String> passwords = passwordService.generateMany(count, length, lower, upper, digits, symbols);
        return Map.of("passwords", passwords);
    }

}

