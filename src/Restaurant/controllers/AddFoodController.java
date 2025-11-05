package Restaurant.controllers;

import Restaurant.RestaurantManagerApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddFoodController {
    private RestaurantManagerApp mainApp;
    @FXML private TextField foodName;
    @FXML private TextField foodCatagory;
    @FXML private TextField foodPrice;

    @FXML
    public void addFoodToMenu(ActionEvent event){
        //TODO add the food item to the restaurant
        System.out.println(foodName.getText()+" "+foodCatagory.getText()+' '+foodPrice.getText());
    }
    @FXML
    public void clearTextFields(ActionEvent eventl){
        foodName.clear();
        foodCatagory.clear();
        foodPrice.clear();
    }
    @FXML
    public void backButtonAction(ActionEvent event){
        mainApp.openHomeScene();
    }
    
    public void setApp(RestaurantManagerApp app){ this.mainApp = app; }
}
