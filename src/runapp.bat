if not exist "../bin" (
    mkdir "../bin"
)

javac -d "../bin" --module-path "../javafx-sdk-17.0.8/lib" --add-modules javafx.controls,javafx.fxml,javafx.graphics App/MainApp.java
java -cp "../bin" --module-path "../javafx-sdk-17.0.8/lib" --add-modules javafx.controls,javafx.fxml,javafx.graphics "App.MainApp"