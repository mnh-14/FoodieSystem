package Components;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class FoodSaleInfo {
    private SimpleStringProperty foodName;
    private SimpleDoubleProperty price;
    private SimpleIntegerProperty quantity;
    public FoodSaleInfo(String name, double price, int quantity){
        foodName = new SimpleStringProperty(name);
        this.price = new SimpleDoubleProperty(price);
        this.quantity = new SimpleIntegerProperty(quantity);
    }
    public FoodSaleInfo(){ this("foodName", 0.00, 0); }
    // public String getfoodName
    public void setFoodName(String name){ this.foodName.set(name);}
    public void setPrice(double price){ this.price.set(price);}
    public void setQuantity(int q){ this.quantity.set(q);}
    public String getFoodName() { return this.foodName.get(); }
    public double getPrice() { return this.price.get(); }
    public int getQuantity() { return this.quantity.get(); }
}
