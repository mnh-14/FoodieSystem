package Restaurant;

import java.io.IOException;
import java.net.SocketException;

import Components.SocketWrapper;
import Components.Requests.FoodDeliveryResponse;
import Components.Requests.FoodOrderRequest;

public class RestaurantConnection {
    private SocketWrapper socketWrapper;
    private RestaurantManagerApp managerApp;
    public RestaurantConnection(SocketWrapper socketWrapper, RestaurantManagerApp managerApp){
        this.socketWrapper = socketWrapper;
        this.managerApp = managerApp;
    }
    
    public void runReadingThread(){
        new Thread(this::readAndResponse).start();
    }
    
    public synchronized void readAndResponse(){
        while(true){
            try{
                System.out.println("[RestaurantApp]: Reading . . .");
                Object object = socketWrapper.readFromServer();
                System.out.println("[RestaurantApp]: recieved :: "+object.getClass().getName());
                handleRequests(object);
                
            }
            catch(SocketException e){
                e.printStackTrace();
                System.out.println("[RestaurantApp]: Closing the thread");
                break;
            }
            catch(IOException e){
                System.out.println("IO exception: ");
                e.printStackTrace();
                break;
            }
            catch(Exception e){
                e.printStackTrace();
                break;
            }
        }
        try{ socketWrapper.closeConnection();}
        catch(Exception e){ e.printStackTrace(); }
    }
    
    public void handleRequests(Object object){
        if (object instanceof FoodOrderRequest)
            handleFoodOrders((FoodOrderRequest)object);
    }
    
    public void handleFoodOrders(FoodOrderRequest request){
        System.out.println("Order: "+request.orderedFoods);
        new RefreshSalesInfo(request, managerApp, this);
    }

    public static class RefreshSalesInfo extends Thread{
        private RestaurantManagerApp mApp;
        private RestaurantConnection rConection;
        private FoodOrderRequest request;
        public RefreshSalesInfo(FoodOrderRequest req,RestaurantManagerApp mApp, RestaurantConnection rConnection){
            this.mApp = mApp; this.rConection = rConnection;
            this.request = req;
            start();
        }
        @Override
        public void run(){
            System.out.println("[Thread]: Giving delivery I guess");
            if (mApp.isAutoDelivery() == true){
                for (int i=0; i<request.orderedFoods.size(); i++){
                    // for (int j=0; j<mApp.restaurant.getFoodMenu().size())
                    int idx = mApp.restaurant.getFoodMenu().indexOf(request.orderedFoods.get(i));
                    mApp.incrementFoodCount(idx);
                }
                FoodDeliveryResponse response = new FoodDeliveryResponse(request.to, request.from, true);
                response.deliveredFood = request.orderedFoods;
                try{ rConection.socketWrapper.writeToServer(response); }
                catch(Exception e){ e.printStackTrace(); }
            }
            else
                System.out.println("Manually deliver: "+request.orderedFoods);
        }
    }
}
