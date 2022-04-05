package com.controller;



import java.net.URL;
import java.util.ResourceBundle;
import com.service.impl.AuthenticationServiceImpl;
import com.view.Home;
import com.view.Login;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

@Controller
public class LoginController implements Initializable{


	@FXML
	private Button btnLogin;

	@FXML
	private PasswordField password;

	@FXML
	private TextField username;

	@FXML
	private Label Error;

	@Autowired
	private AuthenticationServiceImpl authenticationServiceImpl;


	@FXML
	private void loginAction(){


		if(authenticationServiceImpl.authenticate(username.getText(), password.getText())){

			Stage primaryStage = new Stage();
			Home.loadview(btnLogin);

		}else{
			Error.setText("Login Failed.");
		}
	}


	@Override
	public void initialize(URL location, ResourceBundle resources) {

	}
}
