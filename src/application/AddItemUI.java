package application;

import javafx.application.Application;
import application.DashBoardUI;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import pojos.MenuItem;

public class AddItemUI extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Label lblTitle = new Label("Add New Item");
        lblTitle.setFont(new Font("Arial", 26));
        lblTitle.setTextFill(Color.web("#ff6b00"));
        lblTitle.relocate(180, 20);

        Label lblSub = new Label("Add a delicious new item to your menu");
        lblSub.setTextFill(Color.GRAY);
        lblSub.relocate(150, 55);

        Pane card = new Pane();
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
        card.setPrefSize(500, 350);
        card.relocate(80, 90);
        
        Label lblName = new Label("Item Name *");
        lblName.relocate(30, 20);

        Label lblDesc = new Label("Description");
        lblDesc.relocate(30, 80);

        Label lblPrice = new Label("Price (Rs) *");
        lblPrice.relocate(30, 160);

        Label lblCategory = new Label("Category *");
        lblCategory.relocate(260, 160);

        Label lblAvailable = new Label("Available for Order");
        lblAvailable.setFont(new Font("Arial", 14));
        lblAvailable.relocate(30, 230);

        Label lblNote = new Label("Mark this item as available in your menu");
        lblNote.setTextFill(Color.GRAY);
        lblNote.relocate(30, 250);

        TextField txtName = new TextField();
        txtName.setPromptText("e.g., Chicken Tikka Masala");
        txtName.setPrefWidth(420);
        txtName.relocate(30, 40);

        TextArea txtDesc = new TextArea();
        txtDesc.setPromptText("Describe your dish...");
        txtDesc.setPrefSize(420, 60);
        txtDesc.relocate(30, 100);

        TextField txtPrice = new TextField();
        txtPrice.setPromptText("0.00");
        txtPrice.setPrefWidth(180);
        txtPrice.relocate(30, 180);

        ComboBox<Integer> cmbCategory = new ComboBox<>();
        cmbCategory.setPromptText("Select category");
        cmbCategory.setPrefWidth(180);
        cmbCategory.relocate(260, 180);

        cmbCategory.getItems().addAll(1, 2, 3);

        CheckBox chkAvailable = new CheckBox();
        chkAvailable.setSelected(true);
        chkAvailable.relocate(420, 235);

        Button btnCancel = new Button("Cancel");
        btnCancel.setPrefWidth(150);
        btnCancel.setStyle("-fx-background-color: #e0e0e0;");
        btnCancel.relocate(60, 300);
        btnCancel.setOnAction(event->{
    		try {
    			new DashBoardUI().start(new Stage());
    			primaryStage.close();
    		}catch(Exception e) {
    			System.out.println("Erro : " +e.getMessage());
    		}
    		new DashBoardUI();
    	});

        Button btnSave = new Button("Add Item");
        btnSave.setPrefWidth(200);
        btnSave.setStyle("-fx-background-color: #ff6b00; -fx-text-fill: white;");
        btnSave.relocate(250, 300);

        btnSave.setOnAction(e -> {
        	System.out.println("SAVE METHOD CALLED");

            int id = Integer.parseInt(txtName.getText());
            String name = txtName.getText();
            String desc = txtDesc.getText();
            double price = Double.parseDouble(txtPrice.getText());
            boolean available = chkAvailable.isSelected();
            int catId = cmbCategory.getValue();

            MenuItem item = new MenuItem();
            item.setItemId(id);
            item.setName(name);
            item.setDescription(desc);
            item.setPrice(price);
            item.setAvailable(available);
            item.setCategoryId(catId);

            boolean result = new MenuItemDatabase().save(item);

            if (result) {
                System.out.println("Saved Successfully");
            } else {
                System.out.println("Error Saving");
            }
        });

     
        card.getChildren().addAll(
                lblName, txtName,
                lblDesc, txtDesc,
                lblPrice, txtPrice,
                lblCategory, cmbCategory,
                lblAvailable, lblNote, chkAvailable,
                btnCancel, btnSave
        );


        Pane root = new Pane();
        root.setStyle("-fx-background-color: #f5f5f5;");
        root.getChildren().addAll(lblTitle, lblSub, card);

        Scene scene = new Scene(root, 650, 480);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Admin - Add Menu Item");
        primaryStage.show();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
