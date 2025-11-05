package Components;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class RestaurantManagementSystem implements Serializable{
    
    // restaurants object:: Restaurant Name(Uppercase) => Instance of Restaurant
    private HashMap<String, Restaurant> restaurants;
    // Restaurant Catagory => Restaurant Name (original case)
    private HashMap<String, ArrayList<String>> catagoryWiseRestaurant;

    private static final String RESTAURANT_FILE = "Components/restaurant.txt";
    private static final String FOOD_MENU_FILE = "Components/menu.txt";
    

    // Initialise all required object
    // Load data from the database
    public RestaurantManagementSystem() throws Exception{
        restaurants = new HashMap<>();
        catagoryWiseRestaurant = new HashMap<String, ArrayList<String>>();
        // Keep track of the id's and name's of restaurants
        // It'll be helpful when loading food menu
        // Restaurant Id -> Restaurant name
        var idtoName = loadRestaurents();
        loadFoodManu(idtoName);
    }
    

    // a constructor without loading the database
    public RestaurantManagementSystem(int i){
        restaurants = new HashMap<>();
        catagoryWiseRestaurant = new HashMap<String, ArrayList<String>>();
    }
    
    public void setRestaurantsDatabse(HashMap<String, Restaurant> databse){
        this.restaurants = databse;
    }
    
    public HashMap<String, Restaurant> getRestaurantDatabse(){ return this.restaurants; }
    public synchronized void separateRestaurantsByCatagory(){
        for (var iter=restaurants.values().iterator(); iter.hasNext();){
            catagoriseRestaurant(iter.next());
        }
    }

    // Read each line of RESTAURANT_FILE, create Restaurant Object with it,
    // add them to restaurents
    private HashMap<Integer,String> loadRestaurents() throws Exception {
        // Restaurant Id -> Restaurant name
        HashMap <Integer, String> idtoName = new HashMap<>();
        var buffReader = new BufferedReader(new FileReader(RESTAURANT_FILE));
        while(true){
            String line = buffReader.readLine();
            if (line == null) break;
            Restaurant restaurant = new Restaurant(line);
            this.addRestaurant(restaurant);
            idtoName.put(restaurant.getId(), restaurant.getName().toUpperCase());
        }
        buffReader.close();
        return idtoName;
    }
    // Read each line of FOOD_MENU_FILE, create instances of Food class,
    // add them to the food menu, of corresponding restaurant ids
    private void loadFoodManu(HashMap<Integer,String> idtoName) throws Exception{
        var buffReader = new BufferedReader(new FileReader(FOOD_MENU_FILE));
        while(true){
            String line = buffReader.readLine();
            if(line==null) break;
            Food food = new Food(line);
            Restaurant suitableRestaurant = restaurants.get(idtoName.get(food.getRestaurantId()));
            if(suitableRestaurant==null) continue;
            suitableRestaurant.addFood(food);
        }
        buffReader.close();
    }
    
    // Catagorise restaurants based on their catagories
    // Store them in catagoryWiseRestaurant object as:
    //    as  Catagory => Restaurant name (original case)
    private void catagoriseRestaurant(Restaurant restaurant){
        var catagories = restaurant.getCatagories();
        for (int idx = 0; idx<catagories.size(); idx++){
            catagoryWiseRestaurant.putIfAbsent(catagories.get(idx), new ArrayList<String>());
            catagoryWiseRestaurant.get(catagories.get(idx)).add(restaurant.getName());
        }
    }
    // private static void catagoriseRestaurant(Restaurant restaurant, HashMap<String, >){
    //     var catagories = restaurant.getCatagories();
    //     for (int idx = 0; idx<catagories.size(); idx++){
    //         catagoryWiseRestaurant.putIfAbsent(catagories.get(idx), new ArrayList<String>());
    //         catagoryWiseRestaurant.get(catagories.get(idx)).add(restaurant.getName());
    //     }
    // }


    public boolean updateSystemDatabase() throws Exception{
        BufferedWriter restaurantWriter = new BufferedWriter(new FileWriter(RESTAURANT_FILE));
        BufferedWriter menuWriter = new BufferedWriter(new FileWriter(FOOD_MENU_FILE));
        for (var iter = restaurants.values().iterator(); iter.hasNext();){
            var restaurant = iter.next();
            String txtFormat = restaurant.parseToString();
            restaurantWriter.write(txtFormat);
            if(iter.hasNext()) restaurantWriter.write(System.lineSeparator());
            restaurant.addAllFoodToBuffer(menuWriter);
        }
        restaurantWriter.close();
        menuWriter.close();
        return true;
    }

    public static boolean updateSystemDatabase(HashMap<String, Restaurant> restaurants) throws Exception{
        BufferedWriter restaurantWriter = new BufferedWriter(new FileWriter(RESTAURANT_FILE));
        BufferedWriter menuWriter = new BufferedWriter(new FileWriter(FOOD_MENU_FILE));
        for (var iter = restaurants.values().iterator(); iter.hasNext();){
            var restaurant = iter.next();
            String txtFormat = restaurant.parseToString();
            restaurantWriter.write(txtFormat);
            if(iter.hasNext()) restaurantWriter.write(System.lineSeparator());
            restaurant.addAllFoodToBuffer(menuWriter);
        }
        restaurantWriter.close();
        menuWriter.close();
        return true;
    }
    

    // Add new instance of Restaurant class, cross check first
    // if the Restaurant is already available or not
    // Also catagorise the restaurant
    public boolean addRestaurant(Restaurant restaurant){
        if (restaurants.containsValue(restaurant)) return false;
        // Assigning Restaurant Id according to available restaurant
        if (restaurant.getId() < 0) restaurant.setId(restaurants.size()+1);
        restaurants.put(restaurant.getName().toUpperCase(), restaurant);
        catagoriseRestaurant(restaurant);
        return true;
    }

    public static boolean addRestaurant(Restaurant restaurant, HashMap<String, Restaurant> restaurants){
        if (restaurants.containsValue(restaurant)) return false;
        // Assigning Restaurant Id according to available restaurant
        if (restaurant.getId() < 0) restaurant.setId(restaurants.size()+1);
        restaurants.put(restaurant.getName().toUpperCase(), restaurant);
        // catagoriseRestaurant(restaurant);
        return true;
    }
    
    // Add a certain food to a certain restaurant
    public boolean addFoodtoRestaurant(String restaurantName, Food food){
        restaurantName = restaurantName.toUpperCase();
        return restaurants.get(restaurantName).addFood(food);
    }
    // Gives true if and only if, Restaurant name matches any
    // of the Restaurants Absolute name (no substring)
    public boolean containsRestaurant(String restaurantName){
        var restaurant = restaurants.get(restaurantName.toUpperCase());
        if (restaurant == null) return false;
        return true;
    }
    
    public HashMap<String, ArrayList<String>> getCatagoryWiseRestaurants(){
        return this.catagoryWiseRestaurant;
    }

    // Returns a list of Restaurans that matches (fully or partually, like substring)
    // with avaialble restaurant names
    public ArrayList<Restaurant> getRestaurant(String restaurantName){
        ArrayList<Restaurant> rLists = new ArrayList<>();
        for(var iter = restaurants.keySet().iterator(); iter.hasNext(); ){
            String rName = iter.next().toUpperCase();
            if (rName.contains(restaurantName.toUpperCase()))
                rLists.add(restaurants.getOrDefault(rName.toUpperCase(), null));
        }
        return rLists;
    }
    public Restaurant getSpecificRestaurant(String name){
        return restaurants.get(name.toUpperCase());
    }
    // Returns a list of Restaurants that fall under the score range
    public ArrayList<Restaurant> findRestaurantsbyScoreRange(double leftScore, double rightScore){
        var foundRestaurants = new ArrayList<Restaurant>();
        var iterator = restaurants.values().iterator();
        while (iterator.hasNext()){
            Restaurant restaurant = iterator.next();
            if (restaurant.isInScoreRange(leftScore, rightScore))
                foundRestaurants.add(restaurant);
        }
        return foundRestaurants;
    }
    
    // Find on the basis of $/$$/$$
    // Returns a list
    public ArrayList<Restaurant> findRestaurantsByPriceTag(String price){
        var foundRestaurants = new ArrayList<Restaurant>();
        var iterator = restaurants.values().iterator();
        while (iterator.hasNext()){
            Restaurant restaurant = iterator.next();
            if (restaurant.isSamePriceTag(price))
                foundRestaurants.add(restaurant);
        }
        return foundRestaurants;
        
    }
    
    // again, Returns a list of restaurants
    public ArrayList<Restaurant> findRestaurantsByCatagory(String catagory){
        var foundRestaurants = new ArrayList<Restaurant>();
        var iterator = catagoryWiseRestaurant.keySet().iterator();
        while(iterator.hasNext()){
            String availableCatagory = iterator.next();
            // By Doing Sub Catagory, Substring is being matched
            if (Restaurant.isSubCatagory(availableCatagory, catagory))
                catagoryWiseRestaurant.get(availableCatagory).forEach( // for each Restaurant name under catagory
                    (name)->foundRestaurants.add(restaurants.get(name.toUpperCase()))
                );
        }
        return foundRestaurants;
    }
    

    public Restaurant findRestaurantByZipCode(String zipCode){
        var iterator = restaurants.values().iterator();
        while (iterator.hasNext()){
            var restaurant = iterator.next();
            if (restaurant.matchZipCode(zipCode)) return restaurant;
        }
        return null;
    }
    
    // returns Each restaurants, coupled with total food count
    public HashMap<String, Integer> getRestaurantByTotalFood(){
        //restaurantByFoodName: "Restaurant Name" => (total number of food items)
        HashMap<String, Integer> restaurantByFoodNum = new HashMap<>();
        var iterator = restaurants.values().iterator();
        while (iterator.hasNext()){
            var restaurant = iterator.next();
            restaurantByFoodNum.put(restaurant.getName(), restaurant.getFoodCount());
        }
        return restaurantByFoodNum;
    }

    public ArrayList<Food> findCostliestFoodOnRestaurant(String restaurantName){
        Restaurant restaurant = restaurants.get(restaurantName.toUpperCase());
        if (restaurant == null) return null;
        return restaurant.getCostliestFoods();
    }
    
    // Get a Food.FoodCondition object holding searching conditions,
    // from the app, then Search from a certain restaurant or all restaurants
    // Returns a list of all the food items, that matches the condition
    // Returns a Null if Designated restaurant is not found
    // Returns a list with size 0, if no food is found
    public ArrayList<Food> findFoodsByCondition(Food.FoodCondition condition, String restaurantName){
        ArrayList<Food> foodList = new ArrayList<>();
        if(restaurantName==null){
            var iterator = restaurants.values().iterator();
            while(iterator.hasNext()){
                foodList.addAll(iterator.next().findFoods(condition));
            }
        }
        if(restaurantName != null){
            restaurantName = restaurantName.toUpperCase();
            var restaurant = restaurants.get(restaurantName);
            if (restaurant == null) return null;
            foodList.addAll(restaurant.findFoods(condition));
        }
        return foodList;
    }
}