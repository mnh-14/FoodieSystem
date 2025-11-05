package Customers.controllers;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import Components.Food;
// import Components.Restaurant;
import Customers.CustomerApp;
import Customers.components.FoodProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class SearchFoodController implements Initializable{
    // RestaurantManagerApp mainApp;
    CustomerApp mainApp;
    @FXML private AnchorPane rootAnchorPane;
    @FXML private CheckBox specifyRestaurant;
    @FXML private TextField restNameField;
    @FXML private Button findRestaurantName;
    @FXML private ChoiceBox<String> searchOptions;
    @FXML private TextField searchBox;
    @FXML private TextField lowerTextField;
    @FXML private TextField upperTextField;
    @FXML private Label searchLabel;
    @FXML private Button cartButton;
    
    @FXML private TableView<FoodProperty> resultTableView;
    @FXML private TableColumn<FoodProperty, VBox> foodNameCollumn;
    @FXML private TableColumn<FoodProperty, Double>  foodPriceCollumn;
    @FXML private TableColumn<FoodProperty, Button> cartButtonCollumn;

    private String foodSearchOption;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        String options[] = {"Name", "Catagory", "Price Range"};
        searchOptions.getItems().addAll(options);
        searchOptions.setOnAction(this::setSearchOption);
        foodSearchOption = "Name";
        searchLabel.setText("Enter "+foodSearchOption);
        searchOptions.setValue(foodSearchOption);
        setUpResultTable();
    }
    
    private void setUpResultTable(){
        foodNameCollumn.setCellValueFactory(new PropertyValueFactory<>("info"));
        foodPriceCollumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        foodPriceCollumn.setStyle("-fx-alignment: CENTER");
        cartButtonCollumn.setCellValueFactory(new PropertyValueFactory<>("addtoCartButton"));
        cartButtonCollumn.setStyle("-fx-alignment: CENTER");
    }
    
    public void setSearchOption(ActionEvent event){
        foodSearchOption = searchOptions.getValue();
        searchLabel.setText("Enter "+foodSearchOption);
        if (foodSearchOption.equals("Price Range")){
            searchBox.setDisable(true); searchBox.setVisible(false);
            searchBox.clear();
            lowerTextField.setDisable(false); lowerTextField.setVisible(true);
            upperTextField.setDisable(false); upperTextField.setVisible(true);
        }
        else if (!(foodSearchOption.equals("Price Range")) && lowerTextField.isDisable() == false){
            searchBox.setDisable(false); searchBox.setVisible(true);
            lowerTextField.setDisable(true); lowerTextField.setVisible(false);
            upperTextField.setDisable(true); upperTextField.setVisible(false);
            lowerTextField.clear(); upperTextField.clear();
        }
        // else if (foodSearchOption.equals("Costliest Food")){
        //     searchBox.setEditable(false);
        //     searchBox.setDisable(true);
        // }
        // else if (searchBox.isEditable() == false){
        //     searchBox.setEditable(true);
        //     searchBox.setDisable(false);
        // }
    }
    
    @FXML
    public void searchFood(ActionEvent event){
        System.out.println("Searching food by: " + foodSearchOption);
        Food.FoodCondition condition;
        String restaurantName = (specifyRestaurant.isSelected())? restNameField.getText() : null;
        if (foodSearchOption.equals("Price Range"))
            condition = new Food.FoodCondition("Price", Double.parseDouble(lowerTextField.getText()),
                        Double.parseDouble(upperTextField.getText()));
        else 
            condition = new Food.FoodCondition( foodSearchOption, searchBox.getText());
        var result = mainApp.restaurantSys.findFoodsByCondition(condition, restaurantName);
        // System.out.println(result);
        addResultToTable(result);
    }
    
    private void addResultToTable(ArrayList<Food> foodList){
        ObservableList<FoodProperty> result = FXCollections.observableArrayList();
        for (int i=0; i< foodList.size(); i++){
            result.add(new FoodProperty(foodList.get(i), mainApp));
        }
        resultTableView.getItems().clear();
        resultTableView.getItems().addAll(result);
    }
    
    @FXML
    public void setRestaurantName(ActionEvent event){
        //TODO do something
        System.out.println("Find button clicked");
        mainApp.openSelectRestaurantScene();
    }
    public void toggleSceneState(){
        if (rootAnchorPane.isDisable())
            rootAnchorPane.setDisable(false);
        else rootAnchorPane.setDisable(true);
    }
    
    public void setRestaurantName(String name){
        restNameField.setText(name);
    }
    
    @FXML
    public void openHomeScene(ActionEvent event){
        upperTextField.clear();
        lowerTextField.clear();
        searchBox.clear();
        mainApp.openHomeScene();
    }
    @FXML
    public void toggleRestSelection(ActionEvent event){
        if (specifyRestaurant.isSelected() == true){
            restNameField.setDisable(false);
            findRestaurantName.setDisable(false);
        }
        else {
            restNameField.setDisable(true);
            findRestaurantName.setDisable(true);
        }
    }
    @FXML
    public void cartButtonAction(ActionEvent event){
        System.out.println(mainApp.getCart());
        mainApp.openCart();
    }
    
    public void updateCartButton(int cartSize){
        String bttnTxt = "Cart" + ((cartSize==0)? "" : " "+cartSize);
        cartButton.setText(bttnTxt);
        if (cartSize==0){
            cartButton.setStyle("-fx-background-color:#777777");
        }
        else cartButton.setStyle("-fx-background-color:#ff0000");
    }
    
    public void setApp(CustomerApp app){
        this.mainApp = app;
    }
    
}
