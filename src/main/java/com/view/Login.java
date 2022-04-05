package com.view;

import com.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import sun.security.util.ManifestDigester;

import java.io.IOException;

public class Login {

    public static void loadView(Stage stage){

        try {
            FXMLLoader loader = new FXMLLoader(Login.class.getResource("/fxml/Login.fxml"));
            loader.setControllerFactory(Main.getContext()::getBean);
            Parent view = loader.load();
            stage.setScene(new Scene(view));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadLogout(Button btnLogout){

        try {
            FXMLLoader loader = new FXMLLoader(Login.class.getResource("/fxml/Login.fxml"));
            Stage window = (Stage)btnLogout.getScene().getWindow();
            loader.setControllerFactory(Main.getContext()::getBean);
            Parent view = loader.load();
            window.setScene(new Scene(view));
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
