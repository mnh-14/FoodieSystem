package Restaurant.controllers;

import java.util.ArrayList;

import Components.Food;
import Restaurant.RestaurantManagerApp;
// import javafx.beans.value.ChangeListener;
// import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
// import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SalesSceneController {
    private RestaurantManagerApp mainApp;
    private ObservableList<Food> entries;
    @FXML private TableView<Food> dataTable;
    @FXML private TableColumn<Food, String> foodName;
    @FXML private TableColumn<Food, Double> foodPrice;
    @FXML private TableColumn<Food, Integer> numberSold;

    public void setSaleDataTable(ArrayList<Food> food_menu){
        entries = FXCollections.observableArrayList();
        for (int i=0; i<food_menu.size(); i++) entries.add(food_menu.get(i));
        foodName.setCellValueFactory(new PropertyValueFactory<>("nameAndCatagory"));
        foodPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        foodPrice.setStyle("-fx-alignment: CENTER");
        numberSold.setCellValueFactory(new PropertyValueFactory<>("numberofSale"));
        numberSold.setStyle("-fx-alignment: CENTER");
        // dataTable.getSelectionModel().selectedItemProperty().addListener(this::myListener);
        
        dataTable.setItems(entries);
    }
    
    public void incrementFoodSaleInfo(Food food, int size){
        int idx = (entries.indexOf(food));
        entries.get(idx).incrementSellCount(size);
        System.out.println("After increment "+entries.get(idx).getNumberofSale());
        dataTable.refresh();
    }
    public void refreshTable(){ dataTable.refresh(); }
    
    // // public void myListener()
    
    // public void myListener(ObservableValue<? extends Food> observable, Food old, Food newVal){
    //     if (newVal != null){
    //         String txt = "Catagory: "+newVal.getCatagory() + "\nPrice"
    //     }
    // }

    @FXML
    public void backButtonAction(ActionEvent event){
        System.out.println("Back Clicked");
        mainApp.openHomeScene();
    }
    
    public void setApp(RestaurantManagerApp app) { this.mainApp = app; }
    
    @FXML
    public void showSelectedInfo(ActionEvent event){
        int idx = dataTable.getSelectionModel().getSelectedIndex();
        System.out.println("Selection index: "+idx);
        System.out.println(dataTable.getItems().get(idx));
    }
}
