package ci553.happyshop.client.emergency;

import ci553.happyshop.utility.UIStyle;
import ci553.happyshop.utility.WinPosManager;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;



/**
 * The class EmergencyExit used to immediately shut down the entire application.
 * It is a singleton with static access, instantiation is restricted.
 */
public class EmergencyExit {
    private final int WIDTH = UIStyle.EmergencyExitWinWidth;
    private final int HEIGHT = UIStyle.EmergencyExitWinHeight;
    private static EmergencyExit emergencyExit;


    private String[] colors = {"#70303e", "#2a5052", "#312a70",};
    private int currentColorIndex = 0;
    private BorderPane borderPane;

    //used by Main class to get the single instance
    public static EmergencyExit getEmergencyExit() {
        if (emergencyExit == null)
            emergencyExit = new EmergencyExit();
        return emergencyExit;
    }

    //Private constructor creates a shutdown window.
    private EmergencyExit() {
        ImageView ivExit = new ImageView("ShutDown.jpg");
        ivExit.setFitWidth(WIDTH-100);
        ivExit.setFitHeight(WIDTH-100);
        ivExit.setPreserveRatio(true);


        Button btnExit = new Button();
        btnExit.setGraphic(ivExit);
        btnExit.setOnAction(event -> {
            Platform.exit();
            System.exit(0);
        });

        Button btnColorChange = new Button("Change color");
        btnColorChange.setStyle(UIStyle.buttonStyle);
        btnColorChange.setOnAction(event -> changeBackgroundColor());


        borderPane = new BorderPane();


        HBox hbBottom = new HBox(20, btnColorChange, btnExit);
        hbBottom.setAlignment(Pos.CENTER);


        borderPane.setCenter(btnExit);


        borderPane.setCenter(btnExit);


        borderPane.setBottom(btnColorChange);
        BorderPane.setAlignment(btnColorChange, Pos.CENTER);


        borderPane.setStyle(UIStyle.rootStyle);
        Scene scene = new Scene(borderPane, WIDTH, HEIGHT);
        Stage window = new Stage();
        window.setScene(scene);
        window.setTitle("🛒 EXIT");
        WinPosManager.registerWindow(window,WIDTH,HEIGHT);
        window.show();
    }
    private void changeBackgroundColor() {
        currentColorIndex = (currentColorIndex + 1) % colors.length;
        String newColor = colors[currentColorIndex];
        String newStyle = "-fx-background-color: " + newColor + ";";

        borderPane.setStyle(newStyle);
    }
}