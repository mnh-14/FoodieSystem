package Server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

enum ClientType{ restaurant, customer }

public class Client {
    private ClientType type;
    private String name;
    private String otherInfo;
    private Socket socket;
    private ObjectInputStream inputStream;
    private ObjectOutputStream outputStream;
    public boolean running;
    

    public Client(Socket socket) throws IOException{
        System.out.println("[Server]: waiting for io streams");
        this.socket = socket;
        this.outputStream = new ObjectOutputStream(socket.getOutputStream());
        this.inputStream = new ObjectInputStream(socket.getInputStream());
        System.out.println("[Server]: Stream Initiated");
        running = true;
    }
    public void setClientType(ClientType type){ this.type = type; }
    public void setOtherInfo(String info){ this.otherInfo = info; }
    public void setName(String name){ this.name = name; }
    public String getName(){ return this.name; }
    
    public Object readFromClient() throws IOException, ClassNotFoundException{
        return inputStream.readUnshared();
    }
    public void writeToClient(Object object) throws IOException{
        outputStream.writeUnshared(object);
    }
    public void closeConnection() throws IOException{
        inputStream.close();
        outputStream.close();
    }
}
