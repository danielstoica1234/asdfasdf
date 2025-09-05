package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private TextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("JavaFX Calculator");

        Scene scene = new Scene(createContent(), 300, 400);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private VBox createContent() {
        // Create display
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 24px; -fx-padding: 10px; " +
                "-fx-background-color: #2d3748; -fx-text-fill: white; " +
                "-fx-font-family: 'Courier New', monospace;");

        // Create button grid
        GridPane buttonGrid = createButtonGrid();

        // Main layout
        VBox mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #1a202c, #2d3748);");
        mainLayout.getChildren().addAll(display, buttonGrid);

        return mainLayout;
    }

    private GridPane createButtonGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);

        // Button layout - organized like a real calculator
        String[][] buttons = {
                {"C", "±", "%", "÷"},
                {"7", "8", "9", "×"},
                {"4", "5", "6", "-"},
                {"1", "2", "3", "+"},
                {"0", "", ".", "="}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String buttonText = buttons[row][col];
                if (!buttonText.isEmpty()) {
                    Button button = createButton(buttonText);
                    if (buttonText.equals("0")) {
                        // Make the "0" button span 2 columns like real calculators
                        grid.add(button, col, row, 2, 1);
                        col++; // Skip next column
                    } else {
                        grid.add(button, col, row);
                    }
                }
            }
        }

        return grid;
    }

    private Button createButton(String text) {
        Button button = new Button(text);
        button.setMinSize(60, 60);
        button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        // Style different button types with different colors
        if (text.matches("[0-9.]")) {
            // Number buttons - dark gray
            button.setStyle("-fx-background-color: #4a5568; " +
                    "-fx-text-fill: white; " +
                    "-fx-font-size: 18px; " +
                    "-fx-font-weight: bold; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-border-radius: 8px;");
        } else if (text.matches("[+\\-×÷%±=]")) {
            // Operator buttons - blue
            button.setStyle("-fx-background-color: #667eea; " +
                    "-fx-text-fill: white; " +
                    "-fx-font-size: 18px; " +
                    "-fx-font-weight: bold; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-border-radius: 8px;");
        } else {
            // Function buttons (Clear) - red
            button.setStyle("-fx-background-color: #e53e3e; " +
                    "-fx-text-fill: white; " +
                    "-fx-font-size: 18px; " +
                    "-fx-font-weight: bold; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-border-radius: 8px;");
        }

        // Add hover effects for better user experience
        button.setOnMouseEntered(e -> {
            String currentStyle = button.getStyle();
            button.setStyle(currentStyle + "-fx-opacity: 0.8; -fx-scale-x: 1.05; -fx-scale-y: 1.05;");
        });

        button.setOnMouseExited(e -> {
            String currentStyle = button.getStyle();
            button.setStyle(currentStyle.replaceAll("-fx-opacity: 0.8; -fx-scale-x: 1.05; -fx-scale-y: 1.05;", ""));
        });

        // Add click handler
        button.setOnAction(e -> handleButtonClick(text));

        return button;
    }

    private void handleButtonClick(String buttonText) {
        switch (buttonText) {
            case "C":
                clear();
                break;
            case "=":
                calculate();
                break;
            case "±":
                toggleSign();
                break;
            case "%":
                percentage();
                break;
            case "+":
            case "-":
            case "×":
            case "÷":
                setOperator(buttonText);
                break;
            default:
                if (buttonText.matches("[0-9.]")) {
                    appendNumber(buttonText);
                }
        }
    }

    private void clear() {
        currentInput = "";
        operator = "";
        firstNumber = 0;
        display.setText("0");
    }

    private void appendNumber(String number) {
        if (currentInput.equals("0") && !number.equals(".")) {
            currentInput = number;
        } else if (number.equals(".") && currentInput.contains(".")) {
            // Don't allow multiple decimal points
            return;
        } else {
            currentInput += number;
        }
        display.setText(currentInput);
    }

    private void setOperator(String op) {
        if (!currentInput.isEmpty()) {
            if (!operator.isEmpty()) {
                // Chain operations - calculate previous result first
                calculate();
            }
            firstNumber = Double.parseDouble(currentInput);
            operator = op;
            currentInput = "";
        }
    }

    private void calculate() {
        if (!operator.isEmpty() && !currentInput.isEmpty()) {
            double secondNumber = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "×":
                    result = firstNumber * secondNumber;
                    break;
                case "÷":
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        display.setText("Error");
                        clear();
                        return;
                    }
                    break;
            }

            // Format result to avoid unnecessary decimal places
            if (result == (long) result) {
                currentInput = String.valueOf((long) result);
            } else {
                currentInput = String.format("%.8f", result).replaceAll("0*$", "").replaceAll("\\.+$", "");
            }

            display.setText(currentInput);
            operator = "";
            firstNumber = result;
        }
    }

    private void toggleSign() {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            if (currentInput.startsWith("-")) {
                currentInput = currentInput.substring(1);
            } else {
                currentInput = "-" + currentInput;
            }
            display.setText(currentInput);
        }
    }

    private void percentage() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = value / 100;
            currentInput = String.valueOf(value);
            display.setText(currentInput);
        }
    }
}
