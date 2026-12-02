package edu.utsa.cs3443.tabletopvault.group6.controller;

import edu.utsa.cs3443.tabletopvault.group6.model.GameRentalManager;
import edu.utsa.cs3443.tabletopvault.group6.model.Rental;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.control.TableCell;
import java.time.LocalDate;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for checkin-game-screen.fxml.
 * Displays active rentals for one-click game return processing alongside the full rental history log.
 */
public class CheckinGameController {

    @FXML
    private ComboBox<String> activeRentalsComboBox;

    @FXML
    private TableView<Rental> rentalHistoryTableView;

    @FXML
    private TableColumn<Rental, String> gameTitleColumn;

    @FXML
    private TableColumn<Rental, String> customerColumn;

    @FXML
    private TableColumn<Rental, LocalDate> checkoutDateColumn;

    @FXML
    private TableColumn<Rental, LocalDate> returnDateColumn;

    @FXML
    private TableColumn<Rental, Boolean> returnedColumn;

    @FXML
    private Label checkinStatusLabel;

    private GameRentalManager gameRentalManager;

    /**
     * Initializes the check-in dialog and populates active rentals and rental history.
     *
     * @throws FileNotFoundException if data files cannot be accessed
     */
    @FXML
    public void initialize() throws FileNotFoundException {
        gameRentalManager = GameRentalManager.getInstance();

        gameTitleColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getGame().getGameTitle()));

        customerColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getCustomer().getFullName()));

        checkoutDateColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getCheckoutDate()));

        returnDateColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getReturnDate()));

        returnedColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().isReturned()));

        returnDateColumn.setCellFactory(column -> new TableCell<Rental, LocalDate>() {
                    @Override
                    protected void updateItem(LocalDate date, boolean empty) {
                        super.updateItem(date, empty);
                        setText(empty ? null : date == null ? "Not returned" : date.toString());
                    }
                });
        refreshRentals();
    }


    /**
     * Refreshes the active rental dropdown and full rental history ListView.
     */
    private void refreshRentals() {
        List<String> activeItems = gameRentalManager.getRentals().stream()
                .filter(r -> !r.isReturned())
                .map(r -> r.getGame().getGameTitle() + " — " + r.getCustomer().getFullName())
                .collect(Collectors.toList());
        activeRentalsComboBox.setItems(FXCollections.observableArrayList(activeItems));
        rentalHistoryTableView.setItems(FXCollections.observableArrayList(gameRentalManager.getRentals()));
        rentalHistoryTableView.sort();
    }

    /**
     * Marks the selected active rental as returned, restores shelf availability, and saves to disk.
     *
     * @param event Process Return button click event
     */
    @FXML
    void onReturnGameButtonClicked(ActionEvent event) {
        String selected = activeRentalsComboBox.getValue();
        if (selected == null || !selected.contains(" — ")) {
            checkinStatusLabel.setText("Please select an active rental to return.");
            return;
        }
        String[] parts = selected.split(" — ", 2);
        String gameTitle = parts[0].trim();
        String customerName = parts[1].trim();

        if (gameRentalManager.returnGame(gameTitle, customerName)) {
            checkinStatusLabel.setText("Returned \"" + gameTitle + "\" from " + customerName + "!");
            refreshRentals();
        } else {
            checkinStatusLabel.setText("Could not process return.");
        }
    }
}
