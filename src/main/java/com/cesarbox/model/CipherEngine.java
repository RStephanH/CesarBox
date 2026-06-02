package com.cesarbox.model;

/**
 * CipherEngine — Model layer.
 *
 * Handles all Caesar Cipher logic:
 *  - Shift normalization (handles negatives and very large keys)
 *  - Encryption: letters only, preserves case, spaces, punctuation
 *  - Decryption: reverse shift
 */
public class CipherEngine {

    private int key;
    private static final int ALPHABET_SIZE = 26;

    public CipherEngine(int key) {
        this.key = normalizeShift(key);
    }

    // ── Key Management ─────────────────────────────────────────────────────────

    /**
     * Normalizes any integer key into [0, 25].
     * Works for negatives and astronomically large numbers.
     *
     * Examples:
     *   normalizeShift(29)  → 3
     *   normalizeShift(-1)  → 25
     *   normalizeShift(0)   → 0
     */
    public static int normalizeShift(int k) {
        return ((k % ALPHABET_SIZE) + ALPHABET_SIZE) % ALPHABET_SIZE;
    }

    public void setKey(int key) {
        this.key = normalizeShift(key);
    }

    public int getKey() {
        return key;
    }

    // ── Core Algorithm ─────────────────────────────────────────────────────────

    /**
     * Encrypts a plaintext string using the current key.
     *
     * Rules:
     *  - Uppercase letters shift within A-Z
     *  - Lowercase letters shift within a-z
     *  - Non-letter characters (spaces, digits, symbols) are passed through unchanged
     */
    public String encrypt(String plaintext) {
        return process(plaintext, key);
    }

    /**
     * Decrypts a ciphertext string using the current key.
     * Decryption = encryption with the inverse shift (26 - key).
     */
    public String decrypt(String ciphertext) {
        return process(ciphertext, ALPHABET_SIZE - key);
    }

    /**
     * Core shift logic shared by encrypt() and decrypt().
     */
    private String process(String text, int shift) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Input text cannot be null or empty.");
        }

        StringBuilder result = new StringBuilder(text.length());

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                // Shift within A-Z
                result.append((char) ('A' + (c - 'A' + shift) % ALPHABET_SIZE));
            } else if (Character.isLowerCase(c)) {
                // Shift within a-z
                result.append((char) ('a' + (c - 'a' + shift) % ALPHABET_SIZE));
            } else {
                // Preserve spaces, digits, punctuation, etc.
                result.append(c);
            }
        }

        return result.toString();
    }
}
