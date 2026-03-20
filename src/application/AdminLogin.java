package application;

	import javafx.application.Application;
	import javafx.geometry.Insets;
	import javafx.geometry.Pos;
	import javafx.scene.Scene;
	import javafx.scene.control.*;
	import javafx.scene.layout.*;
	import javafx.scene.text.Font;
	import javafx.stage.Stage;

	public class AdminLogin extends Application {

	    @Override
	    public void start(Stage stage) {

	        Label title = new Label("Admin Login");
	        title.setFont(new Font("Arial", 24));

	        TextField username = new TextField();
	        username.setPromptText("Enter Username");
	        username.setPrefWidth(250);

	        PasswordField password = new PasswordField();
	        password.setPromptText("Enter Password");
	        password.setPrefWidth(250);

	        Label message = new Label();
	        message.setStyle("-fx-text-fill: red;");
	        
	        Button loginBtn = new Button("Login");
	        loginBtn.setPrefWidth(250);
	        loginBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-font-weight: bold;");

	        	 loginBtn.setOnAction(e -> {
		                String user = username.getText();
		                String pass = password.getText();

		                boolean valid = new AdminDatabase().login(user, pass);

		                if (valid) {
		                	Label lblMsg = new Label();
		                    lblMsg.setText("Login Successful");

		                    try {
		                        new DashBoardUI().start(new Stage());
		                        stage.close(); // close login window
		                    } catch (Exception ex) {
		                        ex.printStackTrace();
		                    }

		                } else {
		                	Label lblMsg2 = new Label();
		                    lblMsg2.setText("Invalid Username or Password");
		                }
		            });

	        VBox card = new VBox(15, title, username, password, loginBtn, message);
	        card.setAlignment(Pos.CENTER);
	        card.setPadding(new Insets(30));
	        card.setMaxWidth(300);
	        card.setStyle(
	            "-fx-background-color: white;" +
	            "-fx-background-radius: 10;" +
	            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 5);"
	        );

	        StackPane root = new StackPane(card);
	        root.setStyle("-fx-background-color: #f5f5f5;");

	        Scene scene = new Scene(root, 500, 400);

	        stage.setTitle("Admin Login");
	        stage.setScene(scene);
	        stage.show();
	    }

	    public static void main(String[] args) {
	        launch();
	    }
	}

