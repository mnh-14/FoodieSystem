package Components;

import java.io.Serializable;

public class Food implements Serializable{
    private String restaurantName;
    private int restaurantId;
    private String name;
    private String catagory;
    private double price;
    private int numberOfSale;

    public Food(String name,String catagory, double price){
        this.name = name;
        this.catagory = catagory;
        this.price = price;
        this.restaurantName = "-";  // Restaurant name and Id, has to be added next
        this.numberOfSale = 0;
    }
    public Food(String allInfo){
        //allInfo format: ReataurantIn,Catagory,Name,Price,saleNumber
        String[] splited = allInfo.split(",", -1);
        this.restaurantId = Integer.parseInt(splited[0]);
        this.catagory = splited[1];
        this.name = splited[2];
        this.price = Double.parseDouble(splited[3]);
        this.numberOfSale = Integer.parseInt(splited[4]);
    }
    // Some setter and getter functions
    public void setRestaurentId(int id){ this.restaurantId = id; }
    public void setRestaurentName(String name){ this.restaurantName = name; }
    public String getName(){return this.name; }
    public String getRestaurantName(){ return this.restaurantName; }
    public int getRestaurantId(){ return this.restaurantId; }
    public double getPrice(){ return this.price; }
    public String getCatagory(){ return this.catagory; }
    public String getNameAndCatagory(){
        return this.name + "\ncatagory: " + this.catagory;
    }
    public int getNumberofSale(){ return this.numberOfSale; }
    public synchronized void incrementSellCount(int size){ this.numberOfSale+=size; }
    public int getSellCount(){ return this.numberOfSale; }
    

    // A generalised condition matching function
    // Operates according to info in FoodCondition object
    public boolean hasMetCondition(FoodCondition condition){
        if(condition.foodField.equals("PRICE"))
            return isPriceInRange(condition.rangeLeft, condition.rangeRight);
        if(condition.foodField.equals("NAME"))
            return matchName(condition.fieldValue);
        if(condition.foodField.equals("CATAGORY"))
            return matchCatagory(condition.fieldValue);
        return false;
    }
    // Being a substring of category satisfies the requirements
    public boolean matchCatagory(String matchable){
        matchable = matchable.toUpperCase();
        return this.catagory.toUpperCase().contains(matchable);
    }
    public boolean isPriceInRange(double lower, double upper){
        return (lower<=this.price && this.price<=upper);
    }
    // Being a substring of Food Name satisfies the requirements
    public boolean matchName(String matchable){
        String foodName = this.name.toUpperCase();
        matchable = matchable.toUpperCase();
        return foodName.contains(matchable);
    }

    // If two food items have same name, same catagory, and same restaurant(id)
    // they are essentially same food item
    // To use Collection.contains(), Object.equals() must be overridden
    @Override
    public boolean equals(Object obj){
        if(obj==this) return true;
        if(!(obj instanceof Food)) return false;
        Food food = (Food) obj;
        boolean same = this.name.toUpperCase().equals(food.name.toUpperCase())
                        && this.restaurantId==food.restaurantId 
                        && this.catagory.toUpperCase().equals(food.catagory.toUpperCase());
        if (same) return true;
        return false;
    }
    
    public int comparePrice(Food food){
        if (price == food.price) return 0;
        if (price > food.price) return 1;
        return -1;
    }
    
    public void printInfo(){
        System.out.println("______________________________________________________________________________");
        System.out.println("Food name: \""+this.name+"\"\tPrice: "+this.price);
        System.out.println("Food Catagory: "+this.catagory);
        System.out.println("Restaurant: "+this.restaurantName);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    // To write into the database, formated string for a food item
    public String parseToString(){
        // format: ReataurantIn,Catagory,Name,Price
        String string = this.restaurantId +","+ this.catagory +","+ this.name +","+ this.price+","+this.numberOfSale;
        return string;
    }
    
    @Override
    public String toString(){
        return this.name;
    }


    public String getStringForListing(boolean withRestaurant){
        String repr = "Name: " + this.name +
                      "\nCatagory: " + this.catagory+
                      "\nPrice: " + this.price;
        if (withRestaurant == true) repr = repr + "\t\tRestaurant: " + this.restaurantName;
        return repr;
    }

    public FoodSaleInfo getSaleInfo(){
        return new FoodSaleInfo(this.name, this.price, this.numberOfSale);
    }
    
    

    
    // This class can story all types of conditions available for Food items;
    public static class FoodCondition{
        public String foodField;    // Field like "name","catagory","price"
        public String fieldValue;   // value for the specific field
        // For ranged fields
        public double rangeLeft;    // Lower limit
        public double rangeRight;   // Upper limit
        public FoodCondition(String foodField, String fieldValue){
            this.foodField = foodField.toUpperCase();
            this.fieldValue = fieldValue.toUpperCase();
        }
        public FoodCondition(String foodField, double rangeLeft, double rangeRight){
            // Constructors for condition with range
            this.foodField = foodField.toUpperCase();
            this.fieldValue = null;
            this.rangeLeft = rangeLeft;
            this.rangeRight = rangeRight;
        }
    }
}
