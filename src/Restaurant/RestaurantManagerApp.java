package Restaurant;

import java.net.URL;
import java.util.ArrayList;

import Components.Food;
import Components.Restaurant;
import Components.RestaurantManagementSystem;
import Components.SocketWrapper;
import Restaurant.controllers.AddFoodController;
import Restaurant.controllers.FoodMenuController;
import Restaurant.controllers.HomeSceneController;
import Restaurant.controllers.LoginController;
import Restaurant.controllers.NotificationController;
import Restaurant.controllers.SalesSceneController;
// import Restaurant.controllers.SearchFoodController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RestaurantManagerApp {
    // private ArrayList<String> arr;
    // private String restaurantInfo;
    final private String FXML_LOCATION = "/Restaurant/fxml_files/";
    private Boolean autoDelivery;
    public Stage mainStage;
    public Scene homeScene, searchFoodScene, notificationScene, salesScene, loginScene, foodMenuScene, addFoodScene;
    public LoginController loginController;
    public NotificationController notificationController;
    public SalesSceneController salesController;
    // public SearchFoodController searchController;
    public HomeSceneController homeSceneController;
    public FoodMenuController foodMenuController;
    public AddFoodController addFoodController;
    public Restaurant restaurant;
    // private SocketWrapper socketWrapper;
    private RestaurantConnection restaurantConnection;
    
    

    public RestaurantManagerApp(Stage stage){
        mainStage = stage;
        // arr = new ArrayList<String>();
        setupLoginScene();
        setupHomeScene();
        // setupSearchFoodScene();
        setupFoodMenuScene();
        setupSalesScene();
        setupAddFoodScene();
        autoDelivery = true;
        // notificationController = setup_scenes("notifications.fxml").getController();
        // salesController = setup_scenes("sales.fxml").getController();
        // searchController = setup_scenes("search_foods.fxml").getController();
    }
    public RestaurantManagerApp(Stage stage, String info){
        mainStage = stage;
        // arr = new ArrayList<String>();
        setupHomeScene();
        // getRestaurant(info);
        setupSalesScene();
        setupAddFoodScene();
        setupFoodMenuScene();
        autoDelivery = true;
        // mainStage.setScene(homeScene);
    }
    
    
    private void setupHomeScene(){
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
    }

    private void setupLoginScene(){
        URL location = getClass().getResource(FXML_LOCATION+"login_screen.fxml");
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
    private void setupAddFoodScene(){
        URL location = getClass().getResource(FXML_LOCATION+"add_foods.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            addFoodScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        addFoodController = loader.getController();
        addFoodController.setApp(this);
    }
    
    private void getRestaurant(String restName){
        try {
            var system = new RestaurantManagementSystem();
            restaurant = system.getSpecificRestaurant(restName);
            System.out.println(restaurant.briefRespresentation());
            if (restaurant == null) System.out.println("Restaurant not found");
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    // public void setRestaurantbyServer(Restaurant restaurant){
    //     this.restaurant = restaurant;
    // }
    
    public void setOwnRestaurant(Restaurant restaurant){
        this.restaurant = restaurant;
        salesController.setSaleDataTable(restaurant.getFoodMenu());
        setFoodMenuListView();
        setRestaurantInfo();
    }
    public void tweakAutoDelivery(boolean val){ this.autoDelivery = true; }
    public boolean isAutoDelivery(){ return this.autoDelivery; }
    
    public void incrementFoodCount(int idx){
        restaurant.getFoodMenu().get(idx).incrementSellCount(1);
        salesController.refreshTable();
    }
    // private void setupSearchFoodScene(){
    //     URL location = getClass().getResource(FXML_LOCATION+"search_foods.fxml");
    //     FXMLLoader loader = new FXMLLoader();
    //     loader.setLocation(location);
    //     try{
    //         Parent root = loader.load();
    //         searchFoodScene = new Scene(root);
    //     } catch(Exception e){
    //         System.out.println(e);
    //     }
    //     searchController = loader.getController();
    //     searchController.setApp(this);
    // }
    
    private void setupFoodMenuScene(){
        System.out.println("Settin up food menue");
        URL location = getClass().getResource(FXML_LOCATION+"food_menu.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            foodMenuScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        foodMenuController = loader.getController();
        foodMenuController.setApp(this);
    }
    
    private void setupSalesScene(){
        URL location = getClass().getResource(FXML_LOCATION+"sales.fxml");
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(location);
        try{
            Parent root = loader.load();
            salesScene = new Scene(root);
        } catch(Exception e){
            System.out.println(e);
        }
        salesController = loader.getController();
        salesController.setApp(this);
    }

    public void start(SocketWrapper socketWrapper){
        restaurantConnection = new RestaurantConnection(socketWrapper, this);
        // System.out.println("HIHIHHIHIHHUH");
        // System.out.println("HIHIHHIHIHHUH");
        // System.out.println("HIHIHHIHIHHUH");
        // System.out.println("HIHIHHIHIHHUH");
        mainStage.setScene(homeScene);
        restaurantConnection.runReadingThread();
        mainStage.show(); 
    }
    
    public void setRestaurantInfo(){ 
        // this.restaurantInfo = info;
        homeSceneController.updateRestaurantInfo();
    }
    
    public void openHomeScene(){
        mainStage.setScene(homeScene);
        mainStage.show();
    }
    public void goToLoginScene(){
        mainStage.setScene(loginScene);
        mainStage.show();
    }
    // public void openSearchFoodScene(){
    //     mainStage.setScene(searchFoodScene);
    //     mainStage.show();
    // }
    public void openFoodMenuScene(){
        mainStage.setScene(foodMenuScene);
        mainStage.show();
    }
    public void openSalesInfoScene(){
        mainStage.setScene(salesScene);
        mainStage.show();
    }
    public void openAddFoodScene(){
        mainStage.setScene(addFoodScene);
        mainStage.show();
    }
    private void setFoodMenuListView(){
        var arr = new ArrayList<String>();
        for (int i=0; i<restaurant.getFoodMenu().size(); i++){
            arr.add(restaurant.getFoodMenu().get(i).getStringForListing(false));
        }
        foodMenuController.initializeFoodMenu(arr);
    }
    
    //public Stage getMainStage
    public Food getItem(int index){
        return restaurant.getFoodMenu().get(index);
    }
    
    private ArrayList<Food> randomFoods(){
        var array = new ArrayList<Food>();
        for (int i=0; i<15; i++) array.add(new Food("Food_"+i, "Cat_"+i, 0.99*i));
        return array;
    }
    


}
