package Customers.controllers;

import Customers.CustomerApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomeSceneController{
    public CustomerApp mainApp;
    
    @FXML private Label userInfo;
    @FXML private Label address;
    @FXML
    public void searchFoodAction(ActionEvent event){
        System.out.println("Search Food");
        mainApp.openSearchFoodScene();
    }
    @FXML
    public void searchRestaurant(ActionEvent event){
        System.out.println("Search restaurant");
        mainApp.openSearchRestaurantScene();
    }
    
    public void setApp(CustomerApp app){ this.mainApp = app; }
    public void setUserInfo(String info, String addr){
        userInfo.setText(info);
        address.setText(addr);
    }
    public String getUsername(){ return userInfo.getText(); }
    public String getAddress(){ return address.getText(); }
    
}