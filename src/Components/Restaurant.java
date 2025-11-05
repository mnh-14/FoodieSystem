package Components;


import java.io.BufferedWriter;
import java.io.Serializable;
import java.util.ArrayList;
// import java.util.List;
// import Food.FoodCondition;

public class Restaurant implements Serializable{
    private String name;
    private String password;
    private int id;
    private double score;
    private String price;
    private String zipCode;
    private ArrayList<Food> foodMenu;
    private ArrayList<String> catagories;
    private ArrayList<Integer> costliestFoodIndexes;

    // From a formatted string. . .
    public Restaurant(String allInfo){
        // allInfo Format: Id,Name,Score,Price,ZipCode,Category1,Category2,Category3,password
        String[] splited = allInfo.split(",", -1);
        this.id = Integer.parseInt(splited[0]);
        this.name = splited[1];
        this.score = Double.parseDouble(splited[2]);
        this.price = splited[3];
        this.zipCode = splited[4];
        foodMenu = new ArrayList<Food>();
        catagories = new ArrayList<String>();
        costliestFoodIndexes = new ArrayList<Integer>();
        setCatagories(splited[5], splited[6], splited[7]);
        this.password = splited[8];
    }
    // From some required info
    public Restaurant(String name, double score, String price, String zipCode){
        this.name = name;
        this.price = price;
        this.score = score;
        this.zipCode = zipCode;
        this.id = -1; // Restaurant Id has to be added later
        this.password = null;
        foodMenu = new ArrayList<Food>();
        catagories = new ArrayList<String>();
        costliestFoodIndexes = new ArrayList<Integer>();
    }

    public void setId(int id){ this.id = id; }
    public void setCatagories(String ... catagories){
        for (int i=0; i<catagories.length; i++){
            if(catagories[i] != null && !catagories[i].equals(""))
                this.catagories.add(catagories[i]);
        }
    }

    public int getId(){ return this.id; }
    public ArrayList<String> getCatagories(){ return new ArrayList<>(this.catagories); }
    public String getName(){ return this.name; }
    public int getFoodCount(){ return this.foodMenu.size(); }
    public String getZipCode(){ return this.zipCode; }
    public boolean matchPassword(String pass){ return this.password.equals(pass); }
    public void setPassword(String pass){if (this.password == null) this.password=pass; }

    // Add a food item into the food menu. Also cross check
    // if the food is already available or not
    public boolean addFood(Food food){
        // Food items may or may not have restaurant info's updated
        food.setRestaurentId(this.id);
        if(food.getRestaurantName()==null || food.getRestaurantName().equals("-"))
            food.setRestaurentName(this.name);
        // Cros check, if the food already exists or not
        if (foodMenu.contains(food)) return false;
        this.foodMenu.add(food);
        //  Keeping track of Costly foods
        updateCostliestFoodIndex(foodMenu.size()-1);
        return true;
    }
    

    // Return all the costliest food items available on the Manu as an array list
    public ArrayList<Food> getCostliestFoods(){
        ArrayList<Food> foodList = new ArrayList<>();
        for (int i=0; i<costliestFoodIndexes.size(); i++){
            foodList.add(foodMenu.get(costliestFoodIndexes.get(i)));
        }
        return foodList;
    }
    
    
    public void printInfo(){
        System.out.println("______________________________________________________________________________");
        System.out.println("Restaurent Info:");
        System.out.println("\tName:\t"+this.name);
        System.out.println("\tID:\t"+this.id);
        System.out.println("\tScore:\t"+this.score);
        System.out.println("\tPrice:\t"+this.price);
        System.out.println("\tZipCode:\t"+this.zipCode);
        System.out.println("\tCatagories:\t"+this.catagories);
        System.out.println("\tTotal number of Foods: "+this.foodMenu.size());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
    
    public boolean isInScoreRange(double leftScore, double rightScore){
        return (this.score >= leftScore && this.score <= rightScore);
    }
    public boolean isSamePriceTag(String priceTag){
        return (this.price.equals(priceTag));
    }
    public boolean matchZipCode(String zipCode){
        return (this.zipCode.toUpperCase().equals(zipCode.toUpperCase()));
    }
    
    // 2 Restaurants can never have same Name or Same Zip Code
    // On this basis, 2 restaurant object can only be same if
    // they have same Name or Zip code
    @Override
    public boolean equals(Object obj){
        if (obj==this) return true;
        if (!(obj instanceof Restaurant)) return false;
        Restaurant r = (Restaurant) obj;
        boolean condition = (this.name.toUpperCase().equals(r.name.toUpperCase())
                                || this.zipCode.toUpperCase().equals(r.zipCode.toUpperCase()));
        if(condition) return true;
        return false;
    }
        
    // Only $, $$ and $$$ are valid for now
    static boolean isPriceTagValid(String price){
        if (price.equals("$")) return true;
        if (price.equals("$$")) return true;
        if (price.equals("$$$")) return true;
        return false;
    }
    

    static boolean isSameCatagory(String catagory1, String caragory2){
        if (catagory1.toUpperCase().equals(caragory2.toUpperCase()))
            return true;
        return false;
    }

    static boolean isSubCatagory(String mainCatagory, String subCatagory){
        mainCatagory = mainCatagory.toUpperCase();
        subCatagory = subCatagory.toUpperCase();
        if(mainCatagory.contains(subCatagory))
            return true;
        return false;
    }
    
    // After adding each food item, costliest food list has to be updated by this
    // idx is the Index of newly added food item
    private void updateCostliestFoodIndex(int idx){
        // Index 0, means it's only the first food item to be added
        // so it's already the costiest food
        if (idx==0){
            costliestFoodIndexes.add(0);
            return;
        }
        Food newFood = foodMenu.get(idx);
        // All the foods in the CostliestFoodIndex has to be same priced
        // and they'll be costly than all other food items
        // So checking any one (the costliest food list will contain at least one food item)
        // is fine
        Food cFood = foodMenu.get(costliestFoodIndexes.get(0));
        if (newFood.comparePrice(cFood) > 0){
            costliestFoodIndexes.clear();
            costliestFoodIndexes.add(idx);
        }
        else if(newFood.comparePrice(cFood) == 0) costliestFoodIndexes.add(idx);
    }

    
    // Find the food item(s) based on the info given in the condition object
    public ArrayList<Food> findFoods(Food.FoodCondition condition){
        ArrayList<Food> foodList = new ArrayList<>();
        for(int i=0; i<foodMenu.size(); i++){
            if (foodMenu.get(i).hasMetCondition(condition)) foodList.add(foodMenu.get(i));
        }
        return foodList;
    }
    
    // Format the necessary info of the restaurant into a string
    // Used when data is written into some memory
    public String parseToString(){
        String string; // Format: Id,Name,Score,Price,ZipCode,Category1,Category2,Category3
        string = this.id +","+ this.name +","+ this.score +","+
                 this.price +","+ this.zipCode;
        for (int i=0; i<3; i++){
            if(i < this.catagories.size()) string = string +","+this.catagories.get(i);
            else string = string+",";
        }
        string = string+","+this.password;
        return string;
    }
    
    // Add all the food items from the menu into the Buffer given by BuffetWriter's object
    public void addAllFoodToBuffer(BufferedWriter buff) throws Exception{
        for(var iter=foodMenu.iterator(); iter.hasNext();){
            String txtFormat = iter.next().parseToString();
            buff.write(txtFormat);
            // if (iter.hasNext()) 
            buff.write(System.lineSeparator());
        }
    }
    
    public String stringRepresentation(){
        String view = "";
        view = view + "   ID: " + this.id + 
               "\n   Price: " + this.price+
               "\n   Score: " + this.score+
               "\n   ZipCode : " + this.zipCode+
               "\nCatagories : " + this.catagories+
               "\nTotal food item: " + this.foodMenu.size();
        return view;
    }
    
    public String briefRespresentation(){
        String repr = this.name + "\nprice: " + this.price + "\t\tZipCode: " + this.zipCode;
        return repr;
    }
    
    public ArrayList<Food> getFoodMenu(){ return this.foodMenu; }

}