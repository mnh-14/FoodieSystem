package Components.Requests;
import java.io.Serializable;
import Components.Restaurant;

public class RestaurantLoginResponse implements Serializable{
    public boolean validLogin;
    public Restaurant restaurantData;
    public RestaurantLoginResponse(boolean validity, Restaurant restaurant){
        validLogin = validity;
        restaurantData = restaurant;
    }
}
