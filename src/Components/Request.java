package Components;

import java.io.Serializable;
import java.util.HashMap;
// import Components.RequestType;


public class Request implements Serializable{
    // public enum Hashhh{a,b,c,d}
    public enum Types{ customer_login, restaruant_login, food_order, food_delivery }
    public enum HashContent{  username, password, address, foodlist, voucher, entire_database }
    public Types type;
    public String from;
    public String to;
    public HashMap<HashContent, Object> info;
    // private HashMap<String, Restaurant> entireDatabse;

    public Request(Types type, String from, String to){
        this.to = to;
        this.type = type;
        this.from = from;
        info = new HashMap<>();
    }
    
    @Override
    public String toString(){
        return  "A requrest form " +from+" -> "+to;
    }
    
}
