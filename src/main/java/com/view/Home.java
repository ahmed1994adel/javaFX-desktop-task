package com.view;

import com.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Home {

    public static void loadview( Button btnLogin){

        try {

            FXMLLoader loader = new FXMLLoader(Login.class.getResource("/fxml/Home.fxml"));
            Stage window = (Stage)btnLogin.getScene().getWindow();

            loader.setControllerFactory(Main.getContext()::getBean);
            Parent view = loader.load();
            window.setScene(new Scene(view));
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
