package Restaurant.controllers;

import Restaurant.RestaurantManagerApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    private RestaurantManagerApp restaurantApp;
    @FXML public Button loginButton;
    @FXML public Button cancelButton;
    @FXML public TextField userName;
    @FXML public PasswordField password;
    
    @FXML
    public void login(ActionEvent event){
        System.out.println(userName.getText() + password.getText());
        // String info = userName.getText() + "\n ZipCode: 12345" + "\n Total 30 food items" + "\n Price tag: $$$";
        password.clear();
        userName.clear();
        restaurantApp.setRestaurantInfo();
        restaurantApp.openHomeScene();
    }
    
    @FXML
    public void cancel(ActionEvent event){
        System.out.println("Login Cancelled");
        password.clear();
        userName.clear();
    }
    
    public void setApp(RestaurantManagerApp app){
        this.restaurantApp = app;
        System.out.println("Worked");
    }

    
}
