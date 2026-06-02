package com.cesarbox.view;

import java.util.Scanner;

/**
 * TuiView — View layer.
 *
 * Responsibilities:
 *  - All terminal output (menus, prompts, results, errors)
 *  - All user input collection
 *  - ANSI color formatting
 *
 * The controller never prints directly — it always delegates here.
 */
public class TuiView {

    // ── ANSI Color Codes ───────────────────────────────────────────────────────

    private static final String RESET   = "\u001B[0m";
    private static final String RED     = "\u001B[31m";
    private static final String GREEN   = "\u001B[32m";
    private static final String YELLOW  = "\u001B[33m";
    private static final String CYAN    = "\u001B[36m";
    private static final String BOLD    = "\u001B[1m";
    private static final String DIM     = "\u001B[2m";

    private final Scanner scanner;

    public TuiView() {
        this.scanner = new Scanner(System.in);
    }

    // ── Banner & Header ────────────────────────────────────────────────────────

    public void printBanner() {
        System.out.println();
        System.out.println(CYAN + BOLD +
            "  ██████╗███████╗███████╗ █████╗ ██████╗ ██████╗  ██████╗ ██╗  ██╗" + RESET);
        System.out.println(CYAN + BOLD +
            " ██╔════╝██╔════╝██╔════╝██╔══██╗██╔══██╗██╔══██╗██╔═══██╗╚██╗██╔╝" + RESET);
        System.out.println(CYAN + BOLD +
            " ██║     █████╗  ███████╗███████║██████╔╝██████╔╝██║   ██║ ╚███╔╝ " + RESET);
        System.out.println(CYAN + BOLD +
            " ██║     ██╔══╝  ╚════██║██╔══██║██╔══██╗██╔══██╗██║   ██║ ██╔██╗ " + RESET);
        System.out.println(CYAN + BOLD +
            " ╚██████╗███████╗███████║██║  ██║██║  ██║██████╔╝╚██████╔╝██╔╝ ██╗" + RESET);
        System.out.println(CYAN + BOLD +
            "  ╚═════╝╚══════╝╚══════╝╚═╝  ╚═╝╚═╝  ╚═╝╚═════╝  ╚═════╝ ╚═╝  ╚═╝" + RESET);
        System.out.println(DIM + "                   Caesar Cipher — Terminal UI" + RESET);
        System.out.println();
    }

    public void printSeparator() {
        System.out.println(DIM + "  " + "─".repeat(60) + RESET);
    }

    // ── Menu ───────────────────────────────────────────────────────────────────

    public void printMenu(int currentKey) {
        System.out.println();
        printSeparator();
        System.out.println(YELLOW + BOLD + "  MAIN MENU" + RESET +
                           DIM + "  [current key: " + RESET + CYAN + "k=" + currentKey + RESET + DIM + "]" + RESET);
        printSeparator();
        System.out.println(YELLOW + "  [1]" + RESET + " Encrypt a message");
        System.out.println(YELLOW + "  [2]" + RESET + " Decrypt a message");
        System.out.println(YELLOW + "  [3]" + RESET + " Change key (k)");
        System.out.println(YELLOW + "  [0]" + RESET + " Exit");
        printSeparator();
    }

    // ── Prompts & Input ────────────────────────────────────────────────────────

    public String promptChoice() {
        System.out.print(CYAN + "  → Your choice: " + RESET);
        return scanner.nextLine().trim();
    }

    public String promptMessage(String label) {
        System.out.print(CYAN + "  → " + label + ": " + RESET);
        return scanner.nextLine();
    }

    /**
     * Reads an integer from the user safely.
     * Loops until valid input, consuming bad tokens to avoid infinite loops.
     */
    public int promptKey() {
        System.out.print(CYAN + "  → Enter new key (integer): " + RESET);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printError("Invalid key — please enter a whole number (e.g. 3, -7, 100).");
                System.out.print(CYAN + "  → Enter new key (integer): " + RESET);
            }
        }
    }

    // ── Result & Status Output ─────────────────────────────────────────────────

    /**
     * Displays a successful encryption/decryption result in green.
     */
    public void printResult(String label, String value) {
        System.out.println();
        System.out.println(GREEN + BOLD + "  ✔ " + label + RESET);
        System.out.println(GREEN + "    " + value + RESET);
        System.out.println();
    }

    /**
     * Displays an error message in red.
     */
    public void printError(String message) {
        System.out.println(RED + "  ✘ ERROR: " + message + RESET);
    }

    /**
     * Displays an informational/status message in yellow.
     */
    public void printInfo(String message) {
        System.out.println(YELLOW + "  ℹ " + message + RESET);
    }

    /**
     * Displays a success notice (key changed, etc.) in green.
     */
    public void printSuccess(String message) {
        System.out.println(GREEN + "  ✔ " + message + RESET);
    }

    // ── Goodbye ────────────────────────────────────────────────────────────────

    public void printGoodbye() {
        System.out.println();
        printSeparator();
        System.out.println(CYAN + "  Thanks for using CesarBox. Stay encrypted. 🔐" + RESET);
        printSeparator();
        System.out.println();
    }

    // ── Cleanup ────────────────────────────────────────────────────────────────

    public void close() {
        scanner.close();
    }
}
