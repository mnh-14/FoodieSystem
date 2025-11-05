if not exist "../sbin" (
    mkdir "../sbin"
)

javac -d "../sbin" --module-path "../javafx-sdk-17.0.8/lib" --add-modules javafx.controls,javafx.fxml,javafx.graphics Server/SystemServer.java
java -cp "../sbin" --module-path "../javafx-sdk-17.0.8/lib" --add-modules javafx.controls,javafx.fxml,javafx.graphics "Server.SystemServer"