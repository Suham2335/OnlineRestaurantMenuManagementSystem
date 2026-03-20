package application;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MenuItemUI extends Application {

    @Override
    public void start(Stage stage) {

   
        VBox sidebar = new VBox(20);
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color:#f5f5f5; -fx-padding:20;");

        Label logo = new Label("🍴 Marasini Stores");
        logo.setFont(Font.font(16));

        Button btnDashboard = new Button("Dashboard");
        Button btnMenu = new Button("Menu Items");
        Button btnAdd = new Button("Add Item");
        Button btnCategory = new Button("Categories");

        btnMenu.setStyle("-fx-background-color:#ff7a00; -fx-text-fill:white; -fx-background-radius:8;");

        sidebar.getChildren().addAll(logo, btnDashboard, btnMenu, btnAdd, btnCategory);

        Label title = new Label("Menu Items 🍲");
        title.setFont(Font.font(28));
        title.setStyle("-fx-text-fill:#ff6a00; -fx-font-weight:bold;");

        Label subtitle = new Label("Manage your restaurant menu");
        subtitle.setStyle("-fx-text-fill:#666;");

        VBox titleBox = new VBox(title, subtitle);

        Button addBtn = new Button("+ Add Item");
        addBtn.setStyle("-fx-background-color:#ff7a00; -fx-text-fill:white; -fx-background-radius:10; -fx-padding:8 15;");

        BorderPane topBar = new BorderPane();
        topBar.setLeft(titleBox);
        topBar.setRight(addBtn);

        TextField search = new TextField();
        search.setPromptText("Search menu items...");
        search.setPrefWidth(400);
        search.setStyle("-fx-background-radius:10; -fx-padding:10;");

        ComboBox<String> category = new ComboBox<>();
        category.getItems().addAll("All Categories");
        category.setValue("All Categories");
        category.setStyle("-fx-background-radius:10;");

        HBox searchBox = new HBox(10, search, category);
        searchBox.setAlignment(Pos.CENTER_LEFT);

  
        VBox emptyBox = new VBox(10);
        emptyBox.setAlignment(Pos.CENTER);
        emptyBox.setPrefHeight(300);
        emptyBox.setStyle("-fx-border-color:#ccc; -fx-border-radius:10; -fx-border-style:dashed;");

        Label icon = new Label("🍽");
        icon.setFont(Font.font(40));

        Label noItems = new Label("No items found");
        noItems.setFont(Font.font(18));
        noItems.setStyle("-fx-font-weight:bold;");

        Label desc = new Label("Start by adding your first menu item");
        desc.setStyle("-fx-text-fill:#777;");

        Button firstAdd = new Button("Add Your First Item");
        firstAdd.setStyle("-fx-background-color:#ff7a00; -fx-text-fill:white; -fx-background-radius:8;");

        emptyBox.getChildren().addAll(icon, noItems, desc, firstAdd);

        VBox content = new VBox(20, topBar, searchBox, emptyBox);
        content.setStyle("-fx-padding:25;");

       
        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(content);
        root.setStyle("-fx-background-color:#fafafa;");

        Scene scene = new Scene(root, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Menu Items");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}