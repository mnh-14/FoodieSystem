package Server;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.HashMap;

import Components.Food;
import Components.Restaurant;
import Components.Requests.*;


public class ClientManagement {
    public static HashMap<String, Client> allClients;
    public static ArrayList<Object> pendingRequests;
    static{
        allClients = new HashMap<>();
        pendingRequests = new ArrayList<>();
    }
    private Client client;
    private SystemServer systemReference;
    
    public ClientManagement(Socket clientSocket, SystemServer ref) throws IOException{
        client = new Client(clientSocket);
        this.systemReference = ref;
    }
    
    public void manage(){
        var newThread = new Thread(this::readAndResponse);
        newThread.start();
    }
    
    public void readAndResponse(){
        while(client.running){
            try{
                System.out.println("[Server]: Reading . . .");
                Object object = client.readFromClient();
                System.out.println("[Server]: recieved :: "+object.getClass().getName());
                handleRequests(object);
                
            }
            catch(SocketException e){
                e.printStackTrace();
                System.out.println("[Server]: Closing the thread");
                client.running = false;
                // System.exit(-20000000);
            }
            catch(IOException e){
                System.out.println("IO exception: ");
                e.printStackTrace();
                client.running = false;
            }
            catch(Exception e){
                // System.out.println();
                e.printStackTrace();
                client.running = false;
            }
        }
        allClients.remove(client.getName());
        try{ client.closeConnection(); client.running = false;}
        catch(Exception e){ e.printStackTrace(); }
    }
    
    public synchronized void addRequestToPendingList(Object object){
        pendingRequests.add(object);
    }
    public synchronized Client getActiveClient(String name){
        // System.out.println("[in get active client]::");
        return allClients.get(name);
    }
    public synchronized void addClientasConnected(String name){
        allClients.put(name, client);
    }
    
    public void handleRequests(Object request){
        if (request instanceof CustomerLoginRequest){
            handleCustomerLogin((CustomerLoginRequest) request);
        }
        if (request instanceof FoodOrderRequest){
            System.out.println(((FoodOrderRequest)request).orderedFoods);
            handleFoodOrdeRequest((FoodOrderRequest)request);
        }
        if (request instanceof RestaurantLoginRequest){
            handleRestaurantLogin((RestaurantLoginRequest) request);
        }
        if (request instanceof FoodDeliveryResponse){
            handleFoodDeliveryResponse((FoodDeliveryResponse)request);
        }
    }
    
    public void handleRestaurantLogin(RestaurantLoginRequest request){
        Restaurant r = systemReference.getSpecificRestaurant(request.username.toUpperCase());
        boolean valid = false;
        System.out.println("[Client]: Match by "+request.username+" "+request.password);
        // System.out.println("With: Zipcode "+r.getZipCode());
        System.out.println(systemReference.getRestaurants());
        if (r != null){
            String zip = r.getZipCode();
            System.out.println("Zip: "+zip+" Pass"+request.password);
            if (r.matchPassword(request.password)){
                System.out.println("Zip: "+zip+" Pass"+request.password);
                valid = true;
                client.setName(request.from);
                addClientasConnected(request.username);
                new HandlePendingRequests(client, this);
                System.out.println("[Server]: Printing client info !");
                System.out.println(allClients);
            }
        }
        var response = new RestaurantLoginResponse(valid, r);
        System.out.println("[Server]: Writing to Client:: "+response.getClass());
        try{ client.writeToClient(response); }
        catch(Exception e){ e.printStackTrace(); }
    }
    
    public void handleCustomerLogin(CustomerLoginRequest request){
        client.setClientType(ClientType.customer);
        client.setName(request.username);
        client.setOtherInfo(request.address);
        // allClients.put(request.username, client);
        addClientasConnected(request.username);
        new HandlePendingRequests(client, this);

        var response = new CustomerLoginResponse(systemReference.getRestaurants());
        
        System.out.println("[Server]: Writing to client :: "+response.getClass().getName());
        System.out.println("[System]: "+response.restaurantDatabse);
        try{ client.writeToClient(response);}
        catch(IOException e){ e.printStackTrace(); }
    }
    
    public void handleFoodDeliveryResponse(FoodDeliveryResponse response){
        System.out.println("[Server]: handling delivery");
        Client client = getActiveClient(response.to);
        if (client == null) addRequestToPendingList(response);
        else{
            try { client.writeToClient(response); }
            catch(Exception e){ e.printStackTrace(); }
        }
        systemReference.updateSalesInfo(response);
    }
    
    public void handleFoodOrdeRequest(FoodOrderRequest request){
        System.out.println("[Server]: handling food order, creating thread");
        new HandleFoodOrderThread(request, this);
    }

    
    public static class HandleFoodOrderThread extends Thread{
        private FoodOrderRequest request;
        private ClientManagement management;
        public HandleFoodOrderThread(FoodOrderRequest request, ClientManagement manager){
            super("another");
            this.request = request;
            this.management= manager;
            start();
        }

        @Override
        public void run(){
            System.out.println("[Thread]: separating restaurants");
            HashMap<String, FoodOrderRequest> mapping = new HashMap<>();
            for (int i=0; i<request.orderedFoods.size(); i++){
                String rName = request.orderedFoods.get(i).getRestaurantName();
                mapping.putIfAbsent(rName, new FoodOrderRequest(request.from, request.orderAddress, rName));
                mapping.get(rName).orderedFoods.add(request.orderedFoods.get(i));
                mapping.get(rName).to = rName;
            }
            System.out.println("[Thread]: separation"+mapping);
            System.out.println("[Thred]: Again Client Info "+management.allClients);
            for (var iter=mapping.keySet().iterator(); iter.hasNext();){
                String rName = iter.next();
                Client c = management.getActiveClient(rName);
                System.out.println("[Thread]: name & target"+rName+" "+c);
                if (c==null){
                    System.out.println("[Thread]: name "+rName+" has Null value");
                    management.addRequestToPendingList(mapping.get(rName));
                }
                else{
                    System.out.println("[Thread]: name "+rName+" has "+c);
                    System.out.println("[Thread]: Writing to "+rName);
                    try{ c.writeToClient(mapping.get(rName));}
                    catch(Exception e){ e.printStackTrace(); }
                }
            }
        }
    }
    
    public static class HandlePendingRequests extends Thread{
        private Client currentClient;
        private ClientManagement management;
        public HandlePendingRequests(Client curr, ClientManagement management){
            this.currentClient = curr;
            this.management = management;
            start();
        }
        @Override
        public void run(){
            try{Thread.sleep(100);}
            catch(Exception e) {e.printStackTrace();}
            for(int i=0; i<management.pendingRequests.size();i++){
                Object obj = management.pendingRequests.get(i);
                // Client client = null;
                boolean match = false;
                if (obj instanceof FoodOrderRequest){
                    FoodOrderRequest req = (FoodOrderRequest)obj;
                    if (currentClient.getName().equals(req.to)) match = true;
                }
                else if (obj instanceof FoodDeliveryResponse){
                    FoodDeliveryResponse response = (FoodDeliveryResponse)obj;
                    if (currentClient.getName().equals(response.to)) match = true;
                }
                if(match == true){
                    try{ currentClient.writeToClient(obj); }
                    catch(Exception e){ e.printStackTrace(); }
                }
            }
        }
    }

    
}
