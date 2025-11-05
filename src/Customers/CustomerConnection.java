package Customers;

import java.io.IOException;
import java.util.ArrayList;

import Components.Food;
import Components.SocketWrapper;
import Components.Requests.FoodOrderRequest;

public class CustomerConnection {
    private SocketWrapper socketWrapper;
    public CustomerConnection(SocketWrapper socketWrapper){
        this.socketWrapper = socketWrapper;
    }
    
    public void sendCartToServer(String name, String address, ArrayList<Food> cart){
        System.out.println("[CustomerApp]: Sending Cart: ");
        System.out.println(cart);
        var request = new FoodOrderRequest(name, address, new ArrayList<Food>(cart));
        try{
            socketWrapper.writeToServer(request);
        } catch (IOException e){ e.printStackTrace(); }
    }
}
