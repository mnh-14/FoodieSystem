package Components.Requests;

import java.io.Serializable;

public class RestaurantLoginRequest implements Serializable{
    public String from;
    public String username;
    public String password;
    public RestaurantLoginRequest(String from, String name, String pass){
        this.from = from; this.username = name; this.password = pass;
    }
}
