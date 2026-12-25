/*
 * File: MainController.java
 * Author: Magyar Márk
 * Copyright: 2026, Magyar Márk
 * Group: Szoft II/N
 * Date: 2026-12-25
 * Github: https://github.com/DexTher22/herba_dolgozat03
 * Licenc: MIT
 */
package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class MainController {
    @FXML
    private TableView<Herb> herbTable;
    @FXML
    private TableColumn<Herb, Integer> idColumn;
    @FXML
    private TableColumn<Herb, String> nameColumn;
    @FXML
    private Label statusLabel;
    @FXML
    private Button refreshButton;

    private final Repository repository = new HerbRepository();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(cell ->
                new ReadOnlyIntegerWrapper(cell.getValue().getId()).asObject());
        nameColumn.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getName()));
        loadHerbs();
    }

    @FXML
    private void loadHerbs() {
        statusLabel.setText("Adatok betöltése...");
        refreshButton.setDisable(true);

        Task<List<Herb>> task = new Task<List<Herb>>() {
            @Override
            protected List<Herb> call() throws Exception {
                return repository.getHerbs();
            }
        };

        task.setOnSucceeded(event -> {
            List<Herb> herbs = task.getValue();
            herbTable.setItems(FXCollections.observableArrayList(herbs));
            statusLabel.setText("Növények száma: " + herbs.size());
            refreshButton.setDisable(false);
        });

        task.setOnFailed(event -> {
            statusLabel.setText("Nem sikerült betölteni az adatokat.");
            refreshButton.setDisable(false);
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hiba");
            alert.setHeaderText("A REST API nem érhető el vagy hibás választ adott.");
            alert.setContentText("Ellenőrizd, hogy fut-e a szerver a 8000-es porton.");
            alert.showAndWait();
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    @FXML
    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Herba - Gyógynövények");
        alert.setContentText("Név: Magyar Márk\n"
                + "Copyright: 2026, Magyar Márk\n"
                + "Osztály: Szoft II/N\n"
                + "Licenc: MIT\n"
                + "GitHub: DexTher22/herba_dolgozat03");
        alert.showAndWait();
    }

    @FXML
    private void exit() {
        Platform.exit();
    }
}
