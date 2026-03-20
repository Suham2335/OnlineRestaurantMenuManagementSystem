package application;

import application.AddItemUI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class DashBoardUI extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

       
        Pane sidebar = new Pane();
        sidebar.setPrefSize(180, 600);
        sidebar.setStyle("-fx-background-color: #ffffff;");

        Label appName = new Label("Marasini Stores");
        appName.setFont(new Font("Arial", 16));
        appName.setTextFill(Color.web("#ff6b00"));
        appName.relocate(20, 20);

        Button btnDashboard = new Button("Dashboard");
        btnDashboard.setPrefWidth(140);
        btnDashboard.setStyle("-fx-background-color: #ff6b00; -fx-text-fill: white;");
        btnDashboard.relocate(20, 80);

        Button btnMenu = new Button("Menu Items");
        btnMenu.setPrefWidth(140);
        btnMenu.relocate(20, 130);

        Button btnAdd = new Button("Add Item");
        btnAdd.setPrefWidth(140);
        btnAdd.relocate(20, 180);
        btnAdd.setOnAction(event->{
    		try {
    			new AddItemUI().start(new Stage());
    			stage.close();
    		}catch(Exception e) {
    			System.out.println("Erro : " +e.getMessage());
    		}
    		new AddItemUI();
    	});

        Button btnCategory = new Button("Categories");
        btnCategory.setPrefWidth(140);
        btnCategory.relocate(20, 230);

        sidebar.getChildren().addAll(appName, btnDashboard, btnMenu, btnAdd, btnCategory);

        // ===== HEADER =====
        Label lblTitle = new Label("Dashboard");
        lblTitle.setFont(new Font("Arial", 28));
        lblTitle.setTextFill(Color.web("#ff6b00"));
        lblTitle.relocate(220, 20);

        Label lblSub = new Label("Welcome back! Here's your menu overview");
        lblSub.setTextFill(Color.GRAY);
        lblSub.relocate(220, 60);

        Button btnAddItem = new Button("+ Add Item");
        btnAddItem.setStyle("-fx-background-color: #ff6b00; -fx-text-fill: white;");
        btnAddItem.relocate(650, 25);

        // ===== STAT CARDS =====
        Pane card1 = createCard("Total Items", "0", "#3498db");
        card1.relocate(220, 100);

        Pane card2 = createCard("Categories", "5", "#9b59b6");
        card2.relocate(400, 100);

        Pane card3 = createCard("Available", "0", "#2ecc71");
        card3.relocate(580, 100);

        Pane card4 = createCard("Avg Price", "$0", "#f39c12");
        card4.relocate(760, 100);

        // ===== RECENT ITEMS PANEL =====
        Pane recentPanel = new Pane();
        recentPanel.setPrefSize(700, 180);
        recentPanel.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
        recentPanel.relocate(220, 220);

        Label lblRecent = new Label("Recent Menu Items");
        lblRecent.setFont(new Font("Arial", 16));
        lblRecent.relocate(20, 10);

        Label lblEmpty = new Label("No menu items yet");
        lblEmpty.setTextFill(Color.GRAY);
        lblEmpty.relocate(270, 80);

        Button btnFirst = new Button("Add Your First Item");
        btnFirst.setStyle("-fx-background-color: #ff6b00; -fx-text-fill: white;");
        btnFirst.relocate(260, 110);

        recentPanel.getChildren().addAll(lblRecent, lblEmpty, btnFirst);

        // ===== ROOT =====
        Pane root = new Pane();
        root.setStyle("-fx-background-color: #f5f5f5;");
        root.getChildren().addAll(
                sidebar,
                lblTitle, lblSub, btnAddItem,
                card1, card2, card3, card4,
                recentPanel
        );

        Scene scene = new Scene(root, 950, 500);
        stage.setScene(scene);
        stage.setTitle("Dashboard");
        stage.show();
    }
    

    private Pane createCard(String title, String value, String color) {

        Pane card = new Pane();
        card.setPrefSize(150, 90);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15;");

        Label lblTitle = new Label(title);
        lblTitle.setTextFill(Color.GRAY);
        lblTitle.relocate(10, 10);

        Label lblValue = new Label(value);
        lblValue.setFont(new Font("Arial", 22));
        lblValue.setTextFill(Color.web(color));
        lblValue.relocate(10, 40);

        card.getChildren().addAll(lblTitle, lblValue);

        return card;
    }
}