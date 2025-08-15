package com.password.generator;

import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PasswordGeneratorService {

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>/?";

    private final SecureRandom rng = new SecureRandom();

    public String generate(int length, boolean useLower, boolean useUpper, boolean useDigits, boolean useSymbols) {
        if (length <= 0) throw new IllegalArgumentException("Length must be > 0");

        List<String> pools = new ArrayList<>();
        if (useLower) pools.add(LOWER);
        if (useUpper) pools.add(UPPER);
        if (useDigits) pools.add(DIGITS);
        if (useSymbols) pools.add(SYMBOLS);

        if (pools.isEmpty()) throw new IllegalArgumentException("Select at least one character set.");

        StringBuilder masterPool = new StringBuilder();
        for (String s : pools) masterPool.append(s);

        List<Character> chars = new ArrayList<>();
        for (String pool : pools) {
            chars.add(randomChar(pool)); // Ensure at least one from each set
        }

        for (int i = chars.size(); i < length; i++) {
            chars.add(randomChar(masterPool.toString()));
        }

        Collections.shuffle(chars, rng);

        StringBuilder password = new StringBuilder();
        for (char c : chars) password.append(c);
        return password.toString();
    }

    private char randomChar(String pool) {
        return pool.charAt(rng.nextInt(pool.length()));
    }

    public List<String> generateMany(int count, int length, boolean useLower, boolean useUpper, boolean useDigits, boolean useSymbols) {
        if (count <= 0) throw new IllegalArgumentException("Count must be > 0");
        List<String> list = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            list.add(generate(length, useLower, useUpper, useDigits, useSymbols));
        }
        return list;
    }

}
