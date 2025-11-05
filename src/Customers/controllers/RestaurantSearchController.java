package Customers.controllers;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import Components.Restaurant;
import Customers.CustomerApp;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class RestaurantSearchController implements Initializable {
    private CustomerApp mainApp;
    private final String [] searchTypes = {"Name", "Catagory", "Price", "Zip Code", "None"};
    private String currentSearchType;
    // private ArrayList<String> catagoryWiseRestaurantNames;
    private ArrayList<Restaurant> searchResult;
    private Restaurant currentSelectedRestaurant;
    @FXML private ChoiceBox<String> searchOptions;
    @FXML private AnchorPane searchModeAnchor;
    @FXML private AnchorPane selectionModeAnchor;
    @FXML private AnchorPane searchBlock;
    @FXML private ListView<String> restaurantListView;
    @FXML private TextField searchBox;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        searchResult = new ArrayList<>();
        searchOptions.getItems().setAll(searchTypes);
        searchOptions.setValue(searchTypes[0]);
        searchOptions.setOnAction(this::setSearchType);
        currentSearchType = searchTypes[0];
        restaurantListView.getSelectionModel().selectedItemProperty().addListener(this::giveInfo);
    }

    
    public void giveInfo(ObservableValue<? extends String> obs, String oldVal, String newVal){
        if (restaurantListView.getItems().size()==0) return;
        int idx = restaurantListView.getSelectionModel().getSelectedIndex();
        currentSelectedRestaurant = searchResult.get(idx);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Restaurant Info");
        // alert.setGraphic(null);
        // alert.se
        alert.setHeaderText(searchResult.get(idx).getName());
        alert.setContentText(searchResult.get(idx).stringRepresentation());
        alert.showAndWait();
    }
    // public void giveInfo(ObservableValue<? extends Restaurant> obs, Restaurant oldVal, Restaurant newVal){
    //     if (restaurantListView.getItems().size()==0) return;
    //     Restaurant r = restaurantListView.getSelectionModel().getSelectedItem();
    //     Alert alert = new Alert(Alert.AlertType.INFORMATION);
    //     alert.setTitle("Restaurant Info");
    //     alert.setHeaderText("");
    //     alert.setContentText(r.stringRepresentation());
    //     alert.showAndWait();
    // }
    
    @FXML
    public void setSearchType(ActionEvent event){
        currentSearchType = searchOptions.getValue();
        if (currentSearchType.equals(searchTypes[4])){
            searchBlock.setDisable(true);
            viewCatagoryWiseRestaurant();
        }
        else if (searchBlock.isDisable()){
            searchBlock.setDisable(false);
        }
    }
    
    @FXML
    public void searchForRestaurants(ActionEvent event){
        System.out.println("Search clicked");
        if (currentSearchType.equals(searchTypes[4])) return;
        searchResult.clear();
        if (currentSearchType.equals(searchTypes[0]))
            searchResult = mainApp.restaurantSys.getRestaurant(searchBox.getText());
        else if(currentSearchType.equals(searchTypes[1]))
            searchResult = mainApp.restaurantSys.findRestaurantsByCatagory(searchBox.getText());
        else if (currentSearchType.equals(searchTypes[2]))
            searchResult = mainApp.restaurantSys.findRestaurantsByPriceTag(searchBox.getText());
        else if (currentSearchType.equals(searchTypes[3]))
            searchResult.add(mainApp.restaurantSys.findRestaurantByZipCode(searchBox.getText()));
        Alert alert = viewSearchResult();
        if (alert != null) alert.showAndWait();
    }

    private Alert viewSearchResult(){
        if (searchResult.size() == 0){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("No restaurant found !");
            alert.setGraphic(null);
            alert.setContentText("No Restaurant under \""+currentSearchType+"\" Criteria\n"
                                +"    matches with \""+searchBox.getText()+"\"");
            return alert;
        }
        restaurantListView.getItems().clear();
        var r = new ArrayList<String>();
        for (int i=0; i<searchResult.size(); i++) r.add(searchResult.get(i).briefRespresentation());
        restaurantListView.getItems().addAll(r);
        return null;
    }


    @FXML
    public void backButtonAction(ActionEvent event){
        System.out.println("Back Button Clicked");
        searchBox.clear();
        mainApp.openHomeScene();
    }
    
    // @FXML
    // public void cancelSelection(ActionEvent event){
    //     System.out.println("Selection Cancelled");
    //     currentSelectedRestaurant = null;
    //     mainApp.openSearchFoodScene();
    // }
    @FXML
    public void cancelSelection(ActionEvent event){
        System.out.println("Selection Cancelled");
        currentSelectedRestaurant = null;
        Stage s = (Stage)((Node)event.getSource()).getScene().getWindow();
        mainApp.returnSelectedRestaurant(null, s);
    }
    
    @FXML
    public void selectRestaurant(ActionEvent event){
        System.out.println("Selected");
        if (currentSelectedRestaurant == null){
            Alert alert = new Alert(Alert.AlertType.ERROR, "No Restaurant Selected", ButtonType.OK);
            alert.showAndWait();
            return;
        }
        Restaurant r = currentSelectedRestaurant;
        currentSelectedRestaurant = null;
        Stage s = (Stage)((Node)event.getSource()).getScene().getWindow();
        mainApp.returnSelectedRestaurant(r, s);
    }
    @FXML
    public void searchBoxAction(ActionEvent event){
        System.out.println("Searching: "+searchBox.getText());
        System.out.println(event.toString());
    }
    // @FXML
    // public void cancelSelection(ActionEvent event){
        
    // }
    
    
    public void viewCatagoryWiseRestaurant(){
        var catagories = mainApp.restaurantSys.getCatagoryWiseRestaurants();
        var restaurantByCat= new ArrayList<String>();
        searchResult.clear();
        for (var iter = catagories.keySet().iterator(); iter.hasNext();){
            String catagory = iter.next();
            for (int i=0; i<catagories.get(catagory).size(); i++){
                String catagory_restaurant = "Catagory: \"" + catagory + "\"\n:: "
                                            +catagories.get(catagory).get(i);
                restaurantByCat.add(catagory_restaurant);
                var r = mainApp.restaurantSys.getRestaurant(catagories.get(catagory).get(i));
                if (r.size()==0) System.out.println("No restaurant found");
                searchResult.add(r.get(0));
            }
        }
        restaurantListView.getItems().clear();
        restaurantListView.getItems().addAll(restaurantByCat);
    }
    
    public void setMode(String mode){
        if (mode.equals("search") && searchModeAnchor.isDisable()){
            selectionModeAnchor.setDisable(true); selectionModeAnchor.setVisible(false);
            searchModeAnchor.setDisable(false); searchModeAnchor.setVisible(true);
        }
        else if (mode.equals("selection") && selectionModeAnchor.isDisable()){
            searchModeAnchor.setDisable(true); searchModeAnchor.setVisible(false);
            selectionModeAnchor.setDisable(false); selectionModeAnchor.setVisible(true);
            searchResult.clear();
            restaurantListView.getItems().clear();
        }
    }
    
    public void setApp(CustomerApp app){ this.mainApp = app; }
    
    private void clearSearchResult(){
        restaurantListView.getItems().clear();
        searchResult.clear();
    }
    
}
