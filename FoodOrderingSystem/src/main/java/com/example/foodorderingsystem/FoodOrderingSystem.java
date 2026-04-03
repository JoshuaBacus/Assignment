package com.example.foodorderingsystem;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.LinkedHashMap;
import java.util.Map;

public class FoodOrderingSystem extends Application {


    private CheckBox cPizza, cBurger, cFries, cSoftDrinks, cTea, cSundae;


    private RadioButton rbNone, rb5, rb10, rb15;


    private Button btnOrder;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {


        primaryStage.setTitle("Food Ordering System");


        Map<String, Double> menuItems = new LinkedHashMap<>();
        menuItems.put("Pizza",       100.00);
        menuItems.put("Burger",       80.00);
        menuItems.put("Fries",        65.00);
        menuItems.put("Soft Drinks",  55.00);
        menuItems.put("Tea",          50.00);
        menuItems.put("Sundae",       40.00);


        Map<String, Integer> discountOptions = new LinkedHashMap<>();
        discountOptions.put("None",   0);
        discountOptions.put("5% Off",  5);
        discountOptions.put("10% Off", 10);
        discountOptions.put("15% Off", 15);


        cPizza      = new CheckBox();
        cBurger     = new CheckBox();
        cFries      = new CheckBox();
        cSoftDrinks = new CheckBox();
        cTea        = new CheckBox();
        cSundae     = new CheckBox();


        Map<CheckBox, String> checkboxMap = new LinkedHashMap<>();
        checkboxMap.put(cPizza,      "Pizza");
        checkboxMap.put(cBurger,     "Burger");
        checkboxMap.put(cFries,      "Fries");
        checkboxMap.put(cSoftDrinks, "Soft Drinks");
        checkboxMap.put(cTea,        "Tea");
        checkboxMap.put(cSundae,     "Sundae");


        Label foodsHeader = new Label("Foods");
        foodsHeader.setFont(Font.font("SansSerif", FontWeight.BOLD, 14));

        GridPane foodsGrid = new GridPane();
        foodsGrid.setHgap(15);
        foodsGrid.setVgap(8);

        int row = 0;
        for (Map.Entry<CheckBox, String> entry : checkboxMap.entrySet()) {
            CheckBox cb    = entry.getKey();
            String name    = entry.getValue();
            double price   = menuItems.get(name);

            cb.setText(name);
            Label priceLabel = new Label(String.format("Php %.0f", price));

            foodsGrid.add(cb,         0, row);
            foodsGrid.add(priceLabel, 1, row);
            row++;
        }

        VBox foodsColumn = new VBox(8, foodsHeader, foodsGrid);
        foodsColumn.setAlignment(Pos.TOP_CENTER);


        Label discountsHeader = new Label("Discounts");
        discountsHeader.setFont(Font.font("SansSerif", FontWeight.BOLD, 14));

        rbNone = new RadioButton("None");
        rb5    = new RadioButton("5% Off");
        rb10   = new RadioButton("10% Off");
        rb15   = new RadioButton("15% Off");

        ToggleGroup discountGroup = new ToggleGroup();
        rbNone.setToggleGroup(discountGroup);
        rb5.setToggleGroup(discountGroup);
        rb10.setToggleGroup(discountGroup);
        rb15.setToggleGroup(discountGroup);
        rbNone.setSelected(true); // Default: no discount

        VBox discountsBox = new VBox(8, rbNone, rb5, rb10, rb15);

        VBox discountsColumn = new VBox(8, discountsHeader, discountsBox);
        discountsColumn.setAlignment(Pos.TOP_CENTER);


        HBox contentRow = new HBox(30, foodsColumn, discountsColumn);
        contentRow.setAlignment(Pos.TOP_CENTER);


        btnOrder = new Button("Order");
        btnOrder.setPrefWidth(100);
        btnOrder.setOnAction(e -> computeOrder(checkboxMap, menuItems, discountOptions));


        VBox mainLayout = new VBox(15, contentRow, btnOrder);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle("-fx-background-color: #dcdcdc;");

        primaryStage.setScene(new Scene(mainLayout, 380, 300));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void computeOrder(
            Map<CheckBox, String> checkboxMap,
            Map<String, Double> menuItems,
            Map<String, Integer> discountOptions) {


        double total = 0.0;
        for (Map.Entry<CheckBox, String> entry : checkboxMap.entrySet()) {
            if (entry.getKey().isSelected()) {
                total += menuItems.get(entry.getValue());
            }
        }


        int discountPercent = 0;
        if (rb5.isSelected())       discountPercent = discountOptions.get("5% Off");
        else if (rb10.isSelected()) discountPercent = discountOptions.get("10% Off");
        else if (rb15.isSelected()) discountPercent = discountOptions.get("15% Off");

        // Apply discount
        total *= (1 - discountPercent / 100.0);


        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Order Summary");
        alert.setHeaderText(null);
        alert.setContentText(String.format("The total price is Php %.2f", total));
        alert.showAndWait();
    }
}