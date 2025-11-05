package Restaurant.controllers;

import java.util.ArrayList;
import Components.Food;
import Restaurant.RestaurantManagerApp;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;


public class FoodMenuController {
    private RestaurantManagerApp mainApp;
    @FXML private ListView<String> foodMenuView;
    
    public void initializeFoodMenu(ArrayList<String> foodMenu){
        foodMenuView.getItems().addAll(foodMenu);
        foodMenuView.getSelectionModel().selectedItemProperty().addListener(this::selectionChange);
    }
    
    private void selectionChange(ObservableValue<? extends String> Observable, String oldval, String newVal){
        int currentSelectionPos = foodMenuView.getSelectionModel().getSelectedIndex();
        System.out.println(currentSelectionPos);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        Food food = mainApp.getItem(currentSelectionPos);
        alert.setHeaderText("    "+food.getName());
        String info = "Catagory: \""+food.getCatagory() + "\"\nPrice: " + food.getPrice();
        alert.setContentText(info);
        alert.setTitle("Food information");
        alert.showAndWait();
    }
    
    @FXML
    public void backButtonAction(){
        System.out.println("Back: Clicked");
        mainApp.openHomeScene();
    }
    public void setApp(RestaurantManagerApp app){ this.mainApp = app; }
}
