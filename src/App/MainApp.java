package App;
import java.io.IOException;
import java.net.URL;

import Components.Restaurant;
import Customers.CustomerApp;
import Restaurant.RestaurantManagerApp;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainApp extends Application{
    private final String IP_ADDRESS = "127.0.0.1";
    private final int PORT = 44444;
    private ServerConnection serverConnection;
    private String userType;
    private Stage mainStage;
    private Scene welcomeScene, loginScene;
    private LoginController loginController;
    private WelcomeController controller;
    public static void main(String[] args) throws Exception {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage){
        // FXMLLoader mainFxmlLoader = new 
        mainStage = primaryStage;
        try{
            var resources = getClass().getResource("welcome.fxml");
            FXMLLoader mainfxmlLoader = new FXMLLoader();
            mainfxmlLoader.setLocation(resources);
            Parent root = mainfxmlLoader.load();

            controller = mainfxmlLoader.getController();
            controller.setMain(this);
            setupLoginScene();

            welcomeScene = new Scene(root);
            mainStage.setTitle("App");
            mainStage.setScene(welcomeScene);
            mainStage.show();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    public void countinueAsRestaurant(){
        RestaurantManagerApp restaurantApp = new RestaurantManagerApp(mainStage);
        restaurantApp.start(null);
    }
    
    public void backToWelcomeScene(){
        mainStage.setScene(welcomeScene);
        mainStage.show();
    }
    
    public void openLoginScene(){
        serverConnection = new ServerConnection(IP_ADDRESS, PORT);
        if (userType.equals("customer")) loginController.setMode("customer");
        else loginController.setMode("restaurant");
        mainStage.setScene(loginScene);
        mainStage.show();
        try{serverConnection.connectToServer();}
        catch(IOException e){System.out.println("Server not reachable"); e.printStackTrace();}
        //TODO:: Give an alert if server is not reachable;
    }
    // private void setupLoginScene(){
        
    // }
    private void setupLoginScene(){
        URL location = getClass().getResource("login_screen.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            loginScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        loginController = loader.getController();
        loginController.setApp(this);
    }
    
    // public void handleLogin(String userId, String password){
    //     if (userType.equals("restaurant")){
    //         RestaurantManagerApp restaurantApp = new RestaurantManagerApp(mainStage, userId);
    //         restaurantApp.start(null);
    //     }
    //     else if (userType.equals("customer")){
    //         CustomerApp customer = new CustomerApp(mainStage, userId, " ");
    //         customer.startApp(null, null);
    //     }
    // }
    
    public void loginAsCustomer(String username, String address){
        CustomerApp customer = new CustomerApp(mainStage, username, address);
        var database = serverConnection.sendLoginCustomerRequest(username, address);
        mainStage.setTitle(username);
        customer.startApp(database, serverConnection.getConnectedSocket());
    }
    
    public void loginAsRestaurantManager(String username, String password){
        RestaurantManagerApp restaurantApp = new RestaurantManagerApp(mainStage, username);
        System.out.println("[MainApp]: Login by "+username+" "+password);
        Restaurant restaurant = serverConnection.sendLoginAsRestaurantRequest(username, password);
        if (restaurant == null){
            loginController.giveErrorAlert("Name or Password didn't match");
            return;
        }
        else{
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            // System.out.println("Whaaaaaaaaaaaaaaaaaaaaaatttttttttttttttttttttttttttttttttttttt");
            restaurantApp.setOwnRestaurant(restaurant);
            mainStage.setTitle(username);
            restaurantApp.start(serverConnection.getConnectedSocket());
        }
    }

    public void setUserType(String type){
        userType = type;
    }
}
