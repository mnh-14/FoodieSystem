package Customers.components;


import Components.Food;
import Customers.CustomerApp;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
// import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class FoodProperty {
    private Food food;
    private Button addToCartButton;
    private Button removeButton;
    private CustomerApp mainApp;
    // private Double price;
    private VBox vBox;
    public FoodProperty(Food food, CustomerApp app){
        this.food = food;
        this.mainApp = app;
        createButton();
        createInfoVbox();
    }
    
    public FoodProperty(Food food, CustomerApp app, boolean remove){
        this.food = food;
        this.mainApp = app;
        createInfoVbox(remove);
        createRemoveButton();
    }

    private void createInfoVbox(){
        Label name = new Label(food.getName());
        name.setPrefSize(350, 35);
        name.setFont(new Font(16));
        // name.setFont(Font.font(null, null, null, ));
        Label restName = new Label(food.getRestaurantName());
        restName.setPrefSize(350, 20);
        restName.setFont(new Font(12));
        Label catagory = new Label("Catagory: "+food.getCatagory());
        catagory.setPrefSize(350, 20);
        catagory.setFont(new Font(12));
        vBox = new VBox(name, catagory, restName);
        // infoLabel = 
    }
    
    private void createInfoVbox(boolean remove){
        Label name = new Label(food.getName());
        name.setPrefSize(230, 25);
        name.setFont(new Font(13));
        // name.setFont(Font.font(null, null, null, ));
        Label restName = new Label(food.getRestaurantName());
        restName.setPrefSize(230, 15);
        restName.setFont(new Font(10));
        Label catagory = new Label("Catagory: "+food.getCatagory());
        catagory.setPrefSize(230, 15);
        catagory.setFont(new Font(10));
        vBox = new VBox(name, catagory, restName);
        // infoLabel = 
    }

    private void createButton(){
        addToCartButton = new Button("+");
        addToCartButton.setFont(new Font(28));
        addToCartButton.setOnAction((event)->{
            mainApp.addFoodtoCart(food);
            addToCartButton.setStyle("-fx-background-color:#00ff00");
        });
        addToCartButton.setPrefWidth(80);
        addToCartButton.setPrefHeight(30);
    }
    private void createRemoveButton(){
        // System.out.println("Button Created");
        removeButton = new Button("-");
        removeButton.setFont(new Font(18));
        removeButton.setOnAction((event)->{
            mainApp.removeFoodeFromCart(food, this);
            removeButton.setStyle("-fx-background-color:#00ff00");
        });
        removeButton.setPrefWidth(50);
        removeButton.setPrefHeight(25);
    }
    public Food getFood(){ return this.food; }
    public VBox getInfo(){ return this.vBox; }
    public Double getPrice(){ return this.food.getPrice(); }
    public Button getRemoveFromCartButton(){ return this.removeButton; }
    public Button getAddtoCartButton(){ return this.addToCartButton; }
}
