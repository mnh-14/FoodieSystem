package Components.Requests;


import java.io.Serializable;
import java.util.ArrayList;

import Components.Food;

public class FoodDeliveryResponse implements Serializable{
    public String from;
    public String to;
    public ArrayList<Food> deliveredFood;
    public boolean deleveryStatus;
    public FoodDeliveryResponse(String from, String to, boolean status){
        this.from = from; this.to = to;
        this.deleveryStatus = status;
    }
}
