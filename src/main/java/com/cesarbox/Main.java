package com.cesarbox;

import com.cesarbox.controller.AppController;

/**
 * CesarBox — Main Entry Point.
 *
 * Boots the MVC application with a default Caesar key of 3
 * (the classic shift used by Julius Caesar himself).
 */
public class Main {

    public static void main(String[] args) {
        // Default key = 3 (historical default), can be changed at runtime
        int defaultKey = 3;
        AppController controller = new AppController(defaultKey);
        controller.run();
    }
}
