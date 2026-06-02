# CesarBox - Code Operation (English)

This document explains how the **code works** (not the terminal UI).

## Runtime flow

1. `Main` creates `AppController` with default key `3`.
2. `AppController` creates:
   - `CipherEngine` (model, cipher logic)
   - `TuiView` (view, input/output only)
3. `AppController.run()` starts the main loop:
   - read user action
   - dispatch to encrypt / decrypt / change key
   - call model methods and return results

## Responsibilities by layer

- `model/CipherEngine.java`: Caesar algorithm and key normalization.
- `controller/AppController.java`: application orchestration and flow control.
- `view/TuiView.java`: terminal input/output only.

The controller does not implement cipher math, and the model does not print.

## Cipher algorithm

`CipherEngine` keeps key `k` normalized in `[0..25]`:

`normalizeShift(k) = ((k % 26) + 26) % 26`

This guarantees valid behavior for:
- negative keys (`-1 -> 25`)
- large keys (`299 -> 13`)

Core processing rules:
- shift `A-Z` inside uppercase range
- shift `a-z` inside lowercase range
- keep non-letters unchanged (spaces, digits, punctuation)

Decryption uses reverse shift:

`decrypt(text) = process(text, 26 - k)`

## Validation behavior

- Empty or null text is rejected in `CipherEngine.process(...)` with `IllegalArgumentException`.
- `AppController` catches this and forwards the message to the view.
- Key updates always pass through normalization before storage.
