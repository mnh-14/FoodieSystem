package Server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Scanner;

import Components.Restaurant;
import Components.RestaurantManagementSystem;
import Components.Requests.FoodDeliveryResponse;

public class SystemServer {
    public static int PORT = 44444;
    public ServerSocket serverSocket;
    public boolean isServerRunning;
    public Scanner scanner = new Scanner(System.in);
    private HashMap<String, Restaurant> allRestaurant;
    // private RestaurantManagementSystem managementSystem;
    
    
    public SystemServer(){
        System.out.println("Initiating server . . .");
        try{
            serverSocket = new ServerSocket(PORT);
        } catch(IOException e){
            System.out.println("Server initite failed !");
            e.printStackTrace();
            System.exit(-1111);
        }
        isServerRunning = true;
        allRestaurant = getAllRestaurantInfo();
    }
    
    public HashMap<String, Restaurant> getRestaurants(){ return allRestaurant; }
    public Restaurant getSpecificRestaurant(String name){ return allRestaurant.get(name); }

    
    public void stopServer(){
        try{ serverSocket.close(); }
        catch(Exception e) {e.printStackTrace();}
        System.out.println("Server stoped");
    }
    
    private HashMap<String, Restaurant> getAllRestaurantInfo(){
        try{
            var sys = new RestaurantManagementSystem();
            // managementSystem = sys;
            return sys.getRestaurantDatabse();
        } catch(Exception e){
            System.out.println("Reading from file");
            e.printStackTrace();
        }
        // managementSystem = new RestaurantManagementSystem(0);
        return new HashMap<>();
    }
    
    public void handleServerActions(){
        while(isServerRunning){
            System.out.println("[Server]: Enter \"quit\" to close the server");
            System.out.println("[Server]: Enter \"add\" to add new Restaurant");
            String cmd = scanner.nextLine();
            if (cmd.toLowerCase().equals("quit")) isServerRunning = false;
            else if (cmd.toLowerCase().equals("add")){
                try{addRestaurant();}
                catch(Exception e){ e.printStackTrace();}
            }
        }
    }
    public void addRestaurant(){
        System.out.print("Name: ");  String name = scanner.nextLine();
        System.out.print("Score: ");  double score = scanner.nextDouble();
        System.out.print("Price Tag: "); String price = scanner.nextLine();
        System.out.print("Zip Code: "); String zip = scanner.nextLine();
        System.out.print("Catagory 1"); String cat1 = scanner.nextLine();
        System.out.print("Catagory 2"); String cat2 = scanner.nextLine();
        System.out.print("Catagory 3"); String cat3 = scanner.nextLine();
        System.out.print("Set Password: "); String pass = scanner.nextLine();
        Restaurant r = new Restaurant(name, score, price, zip);
        r.setCatagories(cat1, cat2, cat3);
        r.setPassword(pass);
        boolean state = RestaurantManagementSystem.addRestaurant(r, allRestaurant);
        if (state==false) System.out.println("Food addition failed");
    }
    
    public void updateSystemDatabase(){
        try{
            RestaurantManagementSystem.updateSystemDatabase(allRestaurant);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    private void acceptRequests(){
        Socket clientSocket = null;
        while(isServerRunning==true){
            try{
                clientSocket = serverSocket.accept();
                System.out.println("Request incoming");
            }catch(IOException e){
                System.out.println("Exception occurred while whaiting for Connection");
                e.printStackTrace();
                clientSocket = null;
                continue;
            }
            if (isServerRunning == false) break;
            try{
                ClientManagement management = new ClientManagement(clientSocket, this);
                System.out.println("Client Manager Initiated");
                management.manage();
            } catch(IOException e){
                System.out.println("Could not initiate client manager");
            }

        }
        System.out.println("Server is now closing");
        try{ serverSocket.close(); }
        catch(IOException e){ e.printStackTrace(); }
        catch(Exception e){ e.printStackTrace(); }
    }

    public void updateSalesInfo(FoodDeliveryResponse response){
        if (response.deleveryStatus == true){
            new UpdateSalesInfo(response, this);
        }
    }
    
    public static class UpdateSalesInfo extends Thread{
        FoodDeliveryResponse response; SystemServer systemRef;
        public UpdateSalesInfo(FoodDeliveryResponse response, SystemServer ref){
            this.response=response; this.systemRef=ref;
            start();
        }
        @Override
        public void run(){
            // System.out.println(response.from+" ==>>> "+response.to);
            System.out.println("[Thread]: updating delivery responses");
            Restaurant r = systemRef.getSpecificRestaurant(response.from.toUpperCase());
            for (int i=0; i<response.deliveredFood.size(); i++){
                int idx = r.getFoodMenu().indexOf(response.deliveredFood.get(i));
                r.getFoodMenu().get(idx).incrementSellCount(1);
            }
        }
    }
    
    
    public static void main(String[] args) {
        SystemServer system = new SystemServer();  
        System.out.println("Server is now running: ");
        Thread acceptinRequestThread = new Thread(system::acceptRequests);
        acceptinRequestThread.start();
        system.handleServerActions();
        system.updateSystemDatabase();
        System.exit(0);
    }
}


// class AuthorisingThread{
//     public AuthorisingThread(Socket conncetedSocket){
        
//     }
// }
