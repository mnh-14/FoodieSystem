package App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
// import javafx.stage.Stage;

public class WelcomeController {
    private MainApp mainApp;

    @FXML
    public Button countinueAsRestaurantButton;

    @FXML
    public Button continueAsCustomerButton;

    @FXML
    void continueAsCustomer(ActionEvent event){
        System.out.println("Continuing as a customer");
        mainApp.setUserType("customer");
        mainApp.openLoginScene();
    }
    
    @FXML
    void countinueAsRestaurant(ActionEvent event){
        // System.out.println("Continuing as Resaturant Manager");
        mainApp.setUserType("restaurant");
        mainApp.openLoginScene();
    }
    
    public void setMain(MainApp appReference){
        this.mainApp = appReference;
    }
}
