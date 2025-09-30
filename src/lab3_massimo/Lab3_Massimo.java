
package lab3_massimo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 *
 * @author massi
 */
public class Lab3_Massimo extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("User Registration Form");
        BorderPane root = new BorderPane();
        GridPane grid = new GridPane();
        root.setCenter(grid);
        grid.setHgap(10);
        grid.setVgap(10);

        Label firstNameLabel = new Label("First name");
        Label lastNameLabel = new Label("Last name");
        Label emailLabel = new Label("Email");
        Label passwordLabel = new Label("Password");
        Label statusLabel = new Label();
        Label blank = new Label();

        TextField firstNameTextField = new TextField();
        TextField lastNameTextField = new TextField();
        TextField emailTextField = new TextField();
        PasswordField passwordField = new PasswordField();

        Button registerBtn = new Button("Register");
        Button clearBtn = new Button("Clear");

        grid.setPadding(new Insets(25, 25, 25, 25));
        grid.add(blank, 0, 0, 7, 7);
        grid.add(firstNameLabel, 0, 1);
        grid.add(firstNameTextField, 1, 1);

        grid.add(lastNameLabel, 0, 2);
        grid.add(lastNameTextField, 1, 2);

        grid.add(emailLabel, 0, 3);
        grid.add(emailTextField, 1, 3);

        grid.add(passwordLabel, 0, 4);
        grid.add(passwordField, 1, 4);

        grid.add(registerBtn, 0, 5);
        grid.add(clearBtn, 1, 5);
        grid.add(statusLabel, 0, 6);

        registerBtn.setDisable(false);

        clearBtn.setOnAction(e -> {
            firstNameTextField.clear();
            lastNameTextField.clear();
            emailTextField.clear();
            passwordField.clear();
            statusLabel.setText("");
            registerBtn.setDisable(false);
        });

        registerBtn.setOnAction(e -> {
            String firstName = firstNameTextField.getText();
            String lastName = lastNameTextField.getText();
            String email = emailTextField.getText();
            String password = passwordField.getText();

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
                statusLabel.setText("Please fill in all fields.");
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                statusLabel.setText("Invalid email format.");
                return;
            }

            boolean hasLetter = false;
            boolean hasDigit = false;

            for (char c : password.toCharArray()) {
                if (Character.isLetter(c)) {
                    hasLetter = true;
                }
                if (Character.isDigit(c)) {
                    hasDigit = true;
                }
            }

            if (!hasLetter || !hasDigit) {
                statusLabel.setText("Password must contain letters and digits.");
                return;
            }

            statusLabel.setText("Registration successful!");
        });

        Scene scene = new Scene(root, 500, 300);
        stage.setScene(scene);
        stage.show();
    }
    
}
