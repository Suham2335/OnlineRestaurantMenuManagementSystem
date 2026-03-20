package application;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;


public class ReceiptDisplay extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Label lblTitle, lblReceiptId, lblDate, lblItems, lblTotal;
        TextField txtReceiptId, txtDate, txtTotal;
        TextArea txtItems;
        Button btnGenerate, btnClose;

     
        lblTitle = new Label("RESTAURANT RECEIPT");
        lblTitle.setFont(new Font("Arial", 20));
        lblTitle.setTextFill(Color.WHITE);
        lblTitle.relocate(110, 20);

       
        lblReceiptId = new Label("Receipt ID");
        lblReceiptId.setTextFill(Color.WHITE);
        lblReceiptId.relocate(50, 80);

        txtReceiptId = new TextField();
        txtReceiptId.relocate(150, 80);

       
        lblDate = new Label("Date");
        lblDate.setTextFill(Color.WHITE);
        lblDate.relocate(50, 120);

        txtDate = new TextField();
        txtDate.relocate(150, 120);

       
        lblItems = new Label("Items");
        lblItems.setTextFill(Color.WHITE);
        lblItems.relocate(50, 160);

        txtItems = new TextArea();
        txtItems.relocate(150, 160);
        txtItems.setPrefSize(200, 120);

       
        lblTotal = new Label("Total");
        lblTotal.setTextFill(Color.WHITE);
        lblTotal.relocate(50, 300);

        txtTotal = new TextField();
        txtTotal.relocate(150, 300);

       
        btnGenerate = new Button("GENERATE");
        btnGenerate.relocate(100, 350);
        btnGenerate.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");

        btnClose = new Button("CLOSE");
        btnClose.relocate(220, 350);
        btnClose.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

        
        btnGenerate.setOnAction(e -> {

            // Dummy data 
            txtReceiptId.setText("101");
            txtDate.setText(java.time.LocalDate.now().toString());

            txtItems.setText(
                    "Burger x2 = 500\n" +
                    "Pizza x1 = 500\n" +
                    "Coke x1 = 100"
            );

            txtTotal.setText("1100");

            showAlert("Success", "Receipt Generated!");
        });

        btnClose.setOnAction(e -> {
            primaryStage.close();
        });


        Pane pane = new Pane();
        pane.setStyle("-fx-background-color: linear-gradient(to bottom, #1e272e, #485460);");

        pane.getChildren().addAll(
                lblTitle,
                lblReceiptId, txtReceiptId,
                lblDate, txtDate,
                lblItems, txtItems,
                lblTotal, txtTotal,
                btnGenerate, btnClose
        );

        Scene scene = new Scene(pane, 420, 420);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Receipt Viewer");
        primaryStage.show();
    }

   
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}