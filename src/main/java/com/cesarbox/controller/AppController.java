package com.cesarbox.controller;

import com.cesarbox.model.CipherEngine;
import com.cesarbox.view.TuiView;

/**
 * AppController — Controller layer.
 *
 * Orchestrates the application loop:
 *  - Reads user choices from the view
 *  - Calls the appropriate model (CipherEngine) methods
 *  - Sends results back to the view for display
 *
 * The controller contains ZERO business logic and ZERO print statements.
 */
public class AppController {

    private final CipherEngine engine;
    private final TuiView view;
    private boolean running;

    public AppController(int initialKey) {
        this.engine  = new CipherEngine(initialKey);
        this.view    = new TuiView();
        this.running = true;
    }

    // ── Entry Point ────────────────────────────────────────────────────────────

    public void run() {
        view.printBanner();
        view.printInfo("Default key is k=" + engine.getKey() + ". You can change it at any time.");

        while (running) {
            view.printMenu(engine.getKey());
            String choice = view.promptChoice();
            handleChoice(choice);
        }

        view.printGoodbye();
        view.close();
    }

    // ── Choice Dispatcher ──────────────────────────────────────────────────────

    private void handleChoice(String choice) {
        switch (choice) {
            case "1" -> handleEncrypt();
            case "2" -> handleDecrypt();
            case "3" -> handleChangeKey();
            case "0" -> running = false;
            default  -> view.printError("Unknown option '" + choice + "'. Please enter 0, 1, 2, or 3.");
        }
    }

    // ── Actions ────────────────────────────────────────────────────────────────

    private void handleEncrypt() {
        String input = view.promptMessage("Enter plaintext to encrypt");

        if (input == null || input.trim().isEmpty()) {
            view.printError("Input cannot be empty.");
            return;
        }

        try {
            String result = engine.encrypt(input);
            view.printResult("Encrypted (k=" + engine.getKey() + "):", result);
        } catch (IllegalArgumentException e) {
            view.printError(e.getMessage());
        }
    }

    private void handleDecrypt() {
        String input = view.promptMessage("Enter ciphertext to decrypt");

        if (input == null || input.trim().isEmpty()) {
            view.printError("Input cannot be empty.");
            return;
        }

        try {
            String result = engine.decrypt(input);
            view.printResult("Decrypted (k=" + engine.getKey() + "):", result);
        } catch (IllegalArgumentException e) {
            view.printError(e.getMessage());
        }
    }

    private void handleChangeKey() {
        int newKey = view.promptKey();
        int normalized = CipherEngine.normalizeShift(newKey);
        engine.setKey(newKey);

        // Show the raw input AND the normalized value so user understands the math
        if (newKey != normalized) {
            view.printSuccess(
                "Key updated: " + newKey + " → normalized to k=" + normalized +
                " (because " + newKey + " mod 26 = " + normalized + ")"
            );
        } else {
            view.printSuccess("Key updated to k=" + normalized + ".");
        }
    }
}
