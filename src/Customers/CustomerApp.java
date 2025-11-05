package Customers;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;

import Components.Food;
import Components.Restaurant;
import Components.RestaurantManagementSystem;
import Components.SocketWrapper;
import Customers.components.FoodProperty;
import Customers.controllers.CartController;
import Customers.controllers.HomeSceneController;
import Customers.controllers.RestaurantSearchController;
import Customers.controllers.SearchFoodController;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class CustomerApp {
    private CustomerConnection customerConnection;
    public RestaurantManagementSystem restaurantSys;
    private final String FXML_LOCATION = "/Customers/fxml_files/";
    private Stage mainStage;
    private Scene homeScene, searchFoodScene, searchRestaurantScene, cartScene;
    private HomeSceneController homeSceneController;
    private SearchFoodController searchFoodController;
    private RestaurantSearchController restaurantSearchController;
    private CartController cartController;
    private ArrayList<Food> cart;

    public CustomerApp(Stage mainStage, String userInfo, String address){
        cart = new ArrayList<>();
        restaurantSys = new RestaurantManagementSystem(0);
        this.mainStage = mainStage;
        setupHomeScene(userInfo, address);
        setupSearchFoodScene();
        setupSearchRestaurantScene();
        setupCartScene();
    }

    private RestaurantManagementSystem getSystem(){
        RestaurantManagementSystem system;
        try{
            system = new RestaurantManagementSystem();
        } catch(Exception e){
            System.out.println("Files are missing");
            System.out.println("Files are missing");
            System.out.println("Files are missing");
            System.out.println("Files are missing");
            System.out.println("Files are missing");
            System.out.println("Files are missing");
            System.out.println("Files are missing");
            System.out.println(e);
            system = new RestaurantManagementSystem(0);
        }
        return system; 
    }
    
    public void addFoodtoCart(Food food) { 
        cart.add(food);
        searchFoodController.updateCartButton(cart.size());
        cartController.addFoodtoCart(food);
    }
    public void removeFoodeFromCart(Food food, FoodProperty foodProperty){
        cart.remove(food);
        searchFoodController.updateCartButton(cart.size());
        cartController.removeFoodFromCart(foodProperty);
    }
    public ArrayList<Food> getCart(){ return this.cart; }
    
    private void setupHomeScene(String userInfo, String address){
        URL location = getClass().getResource(FXML_LOCATION+"home_screen.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            homeScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        homeSceneController = loader.getController();
        homeSceneController.setApp(this);
        homeSceneController.setUserInfo(userInfo, address);
    }

    private void setupCartScene(){
        URL location = getClass().getResource(FXML_LOCATION+"cart.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            cartScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        cartController = loader.getController();
        cartController.setApp(this);
    }
    
    private void setupSearchFoodScene(){
        URL location = getClass().getResource(FXML_LOCATION+"search_foods.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            searchFoodScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        searchFoodController = loader.getController();
        searchFoodController.setApp(this);
    }

    private void setupSearchRestaurantScene(){
        URL location = getClass().getResource(FXML_LOCATION+"search_restaurant.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            searchRestaurantScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        restaurantSearchController = loader.getController();
        // System.out.println("restaruant search controller: "+restaurantSearchController);
        restaurantSearchController.setApp(this);
    }
    
    public void startApp(HashMap<String, Restaurant> data, SocketWrapper connectedSocket){
        mainStage.setScene(homeScene);
        restaurantSys.setRestaurantsDatabse(data);
        new Thread(restaurantSys::separateRestaurantsByCatagory).start();
        customerConnection = new CustomerConnection(connectedSocket);
        mainStage.show();
    }
    
    public void openHomeScene(){
        mainStage.setScene(homeScene);
        mainStage.show();
    }
    
    public void openSearchFoodScene(){
        mainStage.setScene(searchFoodScene);
        mainStage.show();
    }
    
    // public void openSelectRestaurantScene(){
    //     restaurantSearchController.setMode("selection");
    //     mainStage.setScene(searchRestaurantScene);
    //     mainStage.show();
    // }

    public void openSelectRestaurantScene(){
        restaurantSearchController.setMode("selection");
        searchFoodController.toggleSceneState();
        Stage newStage = new Stage();
        newStage.setScene(searchRestaurantScene);
        newStage.setTitle("Select Restaurant");
        newStage.setX(mainStage.getX()+100);
        newStage.setY(mainStage.getY()+100);
        newStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override public void handle(WindowEvent arg0) { searchFoodController.toggleSceneState(); }
        });
        // newStage.setOnCloseRequest((event)->{
        //     event.consume();
        //     searchFoodController.toggleSceneState();
            
        // });
        newStage.show();
    }
    public void openSearchRestaurantScene(){
        restaurantSearchController.setMode("search");
        mainStage.setScene(searchRestaurantScene);
        mainStage.show();
    }

    public void returnSelectedRestaurant(Restaurant restaurant){
        searchFoodController.setRestaurantName(restaurant.getName());
        openSearchFoodScene();
    }
    public void returnSelectedRestaurant(Restaurant restaurant, Stage openStage){
        searchFoodController.toggleSceneState();
        openStage.close();
        if (restaurant != null)
            searchFoodController.setRestaurantName(restaurant.getName());
    }
    
    public void openCart(){
        searchFoodController.toggleSceneState();
        Stage newStage = new Stage();
        newStage.setTitle("Cart");
        newStage.setScene(cartScene);
        newStage.setOnCloseRequest((event)->{
            event.consume();
            returnToSearchFoodScene(newStage);
        });
        newStage.showAndWait();
    }
    
    public void returnToSearchFoodScene(Stage fromStage){
        searchFoodController.toggleSceneState();
        fromStage.close();
    }
    
    public void clearCartItems(){
        cart.clear();
        System.out.println("Clearing cart itmes: "+cart.size());
        System.out.println(cart);
        searchFoodController.updateCartButton(0);
    }
    
    public void placeOrder(){
        System.out.println("Order to place");
        System.out.println(cart);
        String name = homeSceneController.getUsername();
        String addr = homeSceneController.getAddress();
        customerConnection.sendCartToServer(name, addr, cart);
        clearCartItems();
    }
}
