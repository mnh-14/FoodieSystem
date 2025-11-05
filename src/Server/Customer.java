package Server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import Components.Request;

public class Customer {
    public static void main(String args[]) throws IOException{
        try{
            
            Socket socket = new Socket("127.0.0.1", 44444);
            System.out.println("OIS: ");
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            System.out.println("OOS: ");
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            System.out.println("OS done: ");
            // Request r = new Request(Request.Types.customer_login, "ABCDEF", null);
            Object o = ois.readUnshared();
            System.out.println(o);
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
