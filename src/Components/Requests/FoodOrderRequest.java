package Components.Requests;

import java.io.Serializable;
import java.util.ArrayList;
import Components.Food;

public class FoodOrderRequest implements Serializable {
    public String from;
    public String to;
    public String orderAddress;
    public ArrayList<Food> orderedFoods;
    public FoodOrderRequest(String name, String address, ArrayList<Food> order){
        this.from = name;
        this.orderAddress = address;
        orderedFoods = order;
    }
    public FoodOrderRequest(String from, String address, String to){
        this.from = from;
        this.orderAddress = address;
        this.to = to;
        orderedFoods = new ArrayList<>();
    }
}
