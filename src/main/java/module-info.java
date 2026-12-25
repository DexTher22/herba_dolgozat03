/*
 * File: module-info.java
 * Author: Magyar Márk
 * Copyright: 2026, Magyar Márk
 * Group: Szoft II/N
 * Date: 2026-12-25
 * Github: https://github.com/DexTher22/herba_dolgozat03
 * Licenc: MIT
 */
module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires java.net.http;
    requires com.google.gson;

    opens com.example to javafx.fxml;
    exports com.example;
}
