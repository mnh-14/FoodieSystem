package Restaurant.controllers;

// import Components.Restaurant;
import Restaurant.RestaurantManagerApp;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HomeSceneController{
    private RestaurantManagerApp mainApp;
    
    @FXML private Button logoutButton;
    // @FXML private Label infoLabel;
    @FXML private Button foodMenuButton;
    @FXML private Button notificatioButton;
    @FXML private Label restaurantInfo;
    @FXML private Label restaurantName;
    
    // @FXML
    // public void searchFoods(){
    //     System.out.println("Search food button clicked");
    //     mainApp.openSearchFoodScene();
    // }
    @FXML
    public void addFood(){
        System.out.println("Add food button clicked");
        mainApp.openAddFoodScene();
    }

    @FXML
    public void showNotifications(){
        System.out.println("notification button clicked");
    }
    
    @FXML
    public void showSalesInformation(){
        System.out.println("Sales Information");
        mainApp.openSalesInfoScene();
    }
    
    @FXML
    public void logout(){
        System.out.println("Logut");
        restaurantInfo.setText(" ");
        // mainApp.goToLoginScene();
    }
    
    @FXML
    public void openFoodMenuScene(){
        mainApp.openFoodMenuScene();
    }


    public void setApp(RestaurantManagerApp referece){
        this.mainApp = referece;
    }

    public void updateRestaurantInfo(String rest_info){
        restaurantInfo.setText(rest_info);
    }

    public void updateRestaurantInfo(){
        restaurantName.setText(mainApp.restaurant.getName());
        restaurantInfo.setText(mainApp.restaurant.stringRepresentation());
    }
}
