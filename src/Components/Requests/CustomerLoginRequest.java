package Components.Requests;

import java.io.Serializable;

public class CustomerLoginRequest implements Serializable{
    public String username;
    public String address;
    public CustomerLoginRequest(String name, String addr){
        this.username = name; this.address = addr;
    }    
}
