package Components;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class SocketWrapper {
    private Socket socket;
    private ObjectInputStream inputStream;
    private ObjectOutputStream outputStream;
    public SocketWrapper(String ipAddress, int port) throws IOException{
        socket = new Socket(ipAddress, port);
        inputStream = new ObjectInputStream(socket.getInputStream());
        outputStream = new ObjectOutputStream(socket.getOutputStream());
    }
    public Object readFromServer() throws IOException, ClassNotFoundException{
        return inputStream.readUnshared();
    }
    public void writeToServer(Object object) throws IOException{
        outputStream.writeUnshared(object);
    }

    public void closeConnection() throws IOException{
        inputStream.close();
        outputStream.close();
    }
}
