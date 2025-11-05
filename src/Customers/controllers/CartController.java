package Customers.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import Components.Food;
import Customers.CustomerApp;
import Customers.components.FoodProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
// import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CartController implements Initializable {
    private CustomerApp mainApp;

    @FXML TableView<FoodProperty> cartTableView;
    @FXML TableColumn<FoodProperty, VBox> foodNameCollumn;
    @FXML TableColumn<FoodProperty, Double> foodPriceCollumn;
    @FXML TableColumn<FoodProperty, Button> removeButtonCollumn;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        foodNameCollumn.setCellValueFactory(new PropertyValueFactory<>("info"));
        foodPriceCollumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        removeButtonCollumn.setCellValueFactory(new PropertyValueFactory<>("removeFromCartButton"));
        foodPriceCollumn.setStyle("-fx-alignment: CENTER");
        removeButtonCollumn.setStyle("-fx-alignment: CENTER");
    }
    
    
    @FXML
    public void closeCart(ActionEvent event){
        Stage myStage = (Stage)((Node)event.getSource()).getScene().getWindow();
        mainApp.returnToSearchFoodScene(myStage);
    }
    
    @FXML void clearCart(ActionEvent event){
        cartTableView.getItems().clear();
        mainApp.clearCartItems();
    }
    
    @FXML
    public void placeOrder(ActionEvent event){
        cartTableView.getItems().clear();
        mainApp.placeOrder();
    }

    public void addFoodtoCart(Food food){
        cartTableView.getItems().add(new FoodProperty(food, mainApp, true));
    }
    public void removeFoodFromCart(FoodProperty foodProperty){
        cartTableView.getItems().remove(foodProperty);
    }
    
    // public HBox makeHbox(Food food){
    //     Label name = new Label(food.getName());
    //     name.setFont(new Font(16));
    //     Label restName = new Label(food.getRestaurantName());

    // }j
    public void setApp(CustomerApp app){
        this.mainApp = app;
    }

}
