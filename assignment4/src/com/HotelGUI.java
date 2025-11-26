package com;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * gui app for the hotels
 * allows for sorting by star rating/name or price, and then saving to file
 */

/*
 * gui app for displaying the hotels
 * it allows sorting by name, star rating or its price
 * then saving to file 
 */

public class HotelGUI extends Application {
    private HotelManager hotelManager;
    private ListView<String> hotelListView;
    private ObservableList<String> hotelItems;
    
    // initializing the application
    @Override
    public void start(Stage primaryStage) {
        hotelManager = new HotelManager();
        
        // initializing the UI components
        initializeComponents();
        
        // load the hotels from file
        if (!hotelManager.readHotelsFromFile()) {
            showAlert("Error", "Could not load hotels from Hotels.txt file.");
            return;
        }
        
        // update the display with natural ordering
        hotelManager.sortByNaturalOrder();
        updateListView();
        
        // print to standard output
        hotelManager.printHotels("Natural Ordering (by Star Rating and Name)");
        hotelManager.sortByPrice();
        hotelManager.printHotels("By Lowest Price");
        hotelManager.sortByNaturalOrder();
        // return to natural order for the gui
        
        // creating the layout
        VBox root = createLayout();
        
        // Set up the scene and stage
        Scene scene = new Scene(root, 500, 400);
        primaryStage.setTitle("Hotel Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void initializeComponents() {
        hotelItems = FXCollections.observableArrayList();
        hotelListView = new ListView<>(hotelItems);
        hotelListView.setPrefHeight(300);
    }
    
    /**
     * creates the main layout with controls
     * return the vbox containing the complete UI
     */
    private VBox createLayout() {
        // make buttons
        Button sortByStarsButton = new Button("Sort by Star Rating/Name");
        Button sortByPriceButton = new Button("Sort by Lowest Price");
        Button saveButton = new Button("Save to Sorted.txt");
        sortByStarsButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        
        // set the buttons actions
        sortByStarsButton.setOnAction(e -> {
            hotelManager.sortByNaturalOrder();
            updateListView();
        });
        
        sortByPriceButton.setOnAction(e -> {
            hotelManager.sortByPrice();
            updateListView();
        });
        
        saveButton.setOnAction(e -> {
            if (hotelManager.saveHotelsToFile()) {
                showAlert("Success", "Hotels saved to Sorted.txt successfully!");
            } else {
                showAlert("Error", "Failed to save hotels to file.");
            }
        });
        
        // creating the layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
            new Label("Hotels List:"),
            hotelListView,
            sortByStarsButton,
            sortByPriceButton,
            saveButton
        );
        
        return root;
    }
    
    /**
     * here it updates the ListView with hotel data
     */
    private void updateListView() {
        hotelItems.setAll(hotelManager.getHotelStrings());
    }
    
    /**
     * shows alert dialog
     * 1st param title The alert title
     * 2nd param message The alert message
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    // main method to launch
    public static void main(String[] args) {
        launch(args);
    }
}