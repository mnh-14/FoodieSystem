package App;
// package Restaurant.controllers;

// import Restaurant.RestaurantManagerApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class LoginController {
    // private RestaurantManagerApp restaurantApp;
    private MainApp mainApp;
    @FXML private AnchorPane customerPane;
    @FXML private AnchorPane restaurantPane;
    @FXML public Button loginButton;
    @FXML public Button cancelButton;
    @FXML public TextField userName;
    @FXML public PasswordField password;
    @FXML public TextField customerName;
    @FXML public TextField address;
    
    @FXML
    public void login(ActionEvent event){
        if (customerPane.isDisable()==false){
            String username = customerName.getText();
            String addr = address.getText();
            address.clear(); customerName.clear();
            mainApp.loginAsCustomer(username, addr);
        }
        else{
            String username = userName.getText();
            String pass = password.getText();
            password.clear(); userName.clear();
            mainApp.loginAsRestaurantManager(username, pass);
        }
    }
    
    public void giveErrorAlert(String details){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(details);
        alert.showAndWait();
    }
    
    @FXML
    public void cancel(ActionEvent event){
        System.out.println("Login Cancelled");
        password.clear();
        userName.clear();
        mainApp.backToWelcomeScene();
    }
    
    public void setApp(MainApp app){
        this.mainApp = app;
        System.out.println("Worked");
    }
    
    public void setMode(String mode){
        if (mode.equals("customer") && customerPane.isDisable()){
            restaurantPane.setDisable(true); restaurantPane.setVisible(false);
            customerPane.setDisable(false); customerPane.setVisible(true);
        }
        else if(restaurantPane.isDisable()){
            
            customerPane.setDisable(true); customerPane.setVisible(false);
            restaurantPane.setDisable(false); restaurantPane.setVisible(true);
        }
    }

    
}
