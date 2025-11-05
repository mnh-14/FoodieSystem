package Components.Requests;

import java.io.Serializable;
import java.util.HashMap;

import Components.Restaurant;

public class CustomerLoginResponse implements Serializable{
    public HashMap<String, Restaurant> restaurantDatabse;
    public CustomerLoginResponse(HashMap<String, Restaurant> restaurantDatabse){
        this.restaurantDatabse = restaurantDatabse;
    }
}
