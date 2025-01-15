package org.openjfx;

import javafx.application.Platform;

public class JavaFXInitializer {
    private static boolean initialized = false;

    public static void init() {
        if (!initialized) {
            Platform.startup(() -> {}); // Initialise JavaFX
            initialized = true;
        }
    }
}
