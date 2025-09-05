package com.example.demo;

import javafx.application.Application;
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

import java.util.ArrayList;
import java.util.List;

public class PersonalInformationManager extends Application {

    // Instance variables for your UI components
    private TextField nameField;
    private TextField emailField;
    private TextField phoneField;
    private List<Contact> contacts = new ArrayList<>();
    private String display;

    @Override
    public void start(Stage primaryStage) {
        Scene edit = new Scene(addContactContent(), 400, 320);
        primaryStage.setScene(edit);
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    private Region addContactContent() {
        // Title
        Label title = new Label("Personal Information Manager");
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 20px;");

        // Name Grouping
        HBox name = new HBox(20);
        Label nL = new Label("Name:");
        nameField = new TextField();
        nameField.setPromptText("Enter full name");
        nameField.setStyle("-fx-background-color: -fx-text-box-border, -fx-control-inner-background;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-style: italic;" +
                        "-fx-font-weight: 100;" +
                        "-fx-padding: 10px;" +
                        "-fx-prompt-text-fill: gray;" +
                        "-fx-min-width: 280;");

        // Email Grouping
        Label eL = new Label("Email:");
        emailField = new TextField();
        emailField.setPromptText("name@email.com");
        emailField.setStyle("-fx-background-color: -fx-text-box-border, -fx-control-inner-background;" +
                "-fx-font-size: 12px;" +
                "-fx-font-style: italic;" +
                "-fx-font-weight: 100;" +
                "-fx-padding: 10px;" +
                "-fx-prompt-text-fill: gray;");

        // Phone Number Grouping
        Label pL = new Label("Phone: ");
        phoneField = new TextField();
        phoneField.setPromptText("555-123-4567");
        phoneField.setStyle("-fx-background-color: -fx-text-box-border, -fx-control-inner-background;" +
                "-fx-font-size: 12px;" +
                "-fx-font-style: italic;" +
                "-fx-font-weight: 100;" +
                "-fx-padding: 10px;" +
                "-fx-prompt-text-fill: gray;");

        // Field GripPane
        GridPane fields = new GridPane();
        fields.setVgap(10);
        fields.add(nL, 0, 0);
        fields.add(eL, 0, 1);
        fields.add(pL, 0, 2);
        fields.add(nameField, 1,0);
        fields.add(emailField, 1, 1);
        fields.add(phoneField, 1, 2);
        fields.setAlignment(Pos.CENTER);

        // Add Button
        Button add = new Button("Add" + "\n" + "Contact");
        add.setId("allbtn");
        add.setStyle("-fx-background-color: #3458eb;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: 100;" +
                    "-fx-font-size: 15px;" +
                    "-fx-alignment: center;");

        add.setOnAction(event -> {
            addContact(nameField.getText(), emailField.getText(), phoneField.getText());
        });

        // Clear Button
        Button clear = new Button("Clear Fields");
        clear.setId("allbtn");

        clear.setOnAction(event -> {
            clearFields();
        });

        // View Button
        Button view = new Button("View Fields");
        view.setId("allbtn");

        Label output = new Label();
        view.setOnAction(event -> {
            displayContacts();
            output.setText(display);
        });

        // Button Organization
        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(
                add, clear, view
        );

        buttons.setStyle(
                    "-fx-text-fill: white; " +
                    "-fx-font-size: 18px; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-border-radius: 8px;" +
                    "-fx-alignment: center;");


        VBox contactAdd = new VBox(10);
        contactAdd.getChildren().addAll(
                title, fields, buttons, output
        );

        contactAdd.setStyle("-fx-font-size: 14px; -fx-padding: 10px; " +
                            "-fx-text-fill: black; " +
                            "-fx-font-family: verdana; " +
                            "-fx-alignment: center;" +
                            "-fx-font-weight: bold;");

    return contactAdd;
    }

    private void addContact(String n, String e, String p) {
        Contact temp = new Contact(n, e, p);
        contacts.add(temp);
        clearFields();
    }

    private void clearFields() {
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        nameField.requestFocus();
    }

    private void displayContacts() {
        display = "";
        for(int i = 0; i < contacts.size(); i++){
            display += contacts.get(i).getName() + ", " + contacts.get(i).getEmail() + ", " + contacts.get(i).getPhoneNumber() + "\n";
        }
    System.out.println(display);
    }
}