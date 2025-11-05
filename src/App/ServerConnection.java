package App;

import java.io.IOException;
// import java.io.ObjectInputStream;
// import java.io.ObjectOutputStream;
// import java.net.Socket;
import java.util.HashMap;

// import Components.RequestType;
import Components.Restaurant;
import Components.SocketWrapper;
import Components.Requests.CustomerLoginRequest;
import Components.Requests.CustomerLoginResponse;
import Components.Requests.RestaurantLoginRequest;
import Components.Requests.RestaurantLoginResponse;

public class ServerConnection {
    private int port;
    private String ipAddress;
    private SocketWrapper socketWrapper;
    
    public ServerConnection(String ip, int port){
        this.ipAddress = ip;
        this.port = port;
    }
    
    public void connectToServer() throws IOException{
        socketWrapper = new SocketWrapper(ipAddress, port);
    }
    
    public HashMap<String, Restaurant> sendLoginCustomerRequest(String username, String address){
        var request = new CustomerLoginRequest(username, address);

        System.out.println("[App]: Sending "+request.getClass());
        try{socketWrapper.writeToServer(request);}
        catch(IOException e) { e.printStackTrace(); return null;}
        
        return getAllInfo();
    }
    
    public Restaurant sendLoginAsRestaurantRequest(String username, String password){
        var request = new RestaurantLoginRequest(username, username, password);
        System.out.println("[App]: Sending: "+request.getClass());
        try{ socketWrapper.writeToServer(request); }
        catch(IOException e) {e.printStackTrace(); return null;}

        return getRestaurantInfoFromServer();
    }
    
    private Restaurant getRestaurantInfoFromServer(){
        try{
            var respone = socketWrapper.readFromServer();
            if (respone instanceof RestaurantLoginResponse){
                RestaurantLoginResponse r = (RestaurantLoginResponse) respone;
                System.out.println(r.validLogin+" restaurant " +r.restaurantData);
                if (r.validLogin == true) return r.restaurantData;
                else return null;
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    
    private HashMap<String, Restaurant> getAllInfo(){
        System.out.println("[App]: Trying to recieve Response");
        try{
            Object obj = socketWrapper.readFromServer();
            System.out.println("[App]: Recieved: "+obj.getClass());
            if (obj instanceof CustomerLoginResponse){
                return ((CustomerLoginResponse) obj).restaurantDatabse;
            }
        } catch(IOException e){ e.printStackTrace(); }
        catch (Exception e){ e.printStackTrace(); }
        return null;
    }
    
    // public Socket getSocket(){return this.socket; }
    // public ObjectInputStream getInputStream(){ return this.inputSteam; }
    // public ObjectOutputStream getOutputStream(){ return this.outputStream; }
    public SocketWrapper getConnectedSocket(){ return this.socketWrapper; }
}
