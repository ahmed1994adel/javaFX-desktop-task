package com.controller;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import com.helper.QRCode;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.model.Client;
import com.service.impl.ClientServiceImpl;
import com.view.Home;
import com.view.Login;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;


import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Callback;




@Controller
public class ClientController implements Initializable{

	@FXML
	private Button btnLogout;

	@FXML
	private Label userId;

	@FXML
	private TextField name;

	@FXML
	private TextField phone;

	@FXML
	private DatePicker dob;

	@FXML
	private RadioButton rbMale;

	@FXML
	private ToggleGroup gender;

	@FXML
	private RadioButton rbFemale;

	@FXML
	private TextField email;

	@FXML
	private Button reset;

	@FXML
	private Button saveUser;

	@FXML
	private TableView<Client> userTable;

	@FXML
	private TableColumn<Client, Long> colUserId;

	@FXML
	private TableColumn<Client, String> colName;

	@FXML
	private TableColumn<Client, LocalDate> colDOB;

	@FXML
	private TableColumn<Client, String> colGender;

	@FXML
	private TableColumn<Client, String> colEmail;

	@FXML
	private TableColumn<Client, String> colPhone;

	@FXML
	private TableColumn<Client, Boolean> colEdit;

	@FXML
	private MenuItem deleteUsers;



	@Autowired
	private ClientServiceImpl clientService;

	private ObservableList<Client> clientList = FXCollections.observableArrayList();

	@FXML
	private void exit(ActionEvent event) {
		Platform.exit();
	}

	/**
	 * Logout and go to the login page
	 */
	@FXML
	private void logout(ActionEvent event) throws IOException {
		Login.loadLogout(btnLogout);
	}

	@FXML
	void reset(ActionEvent event) {
		clearFields();
	}

	@FXML
	private void saveUser(ActionEvent event){

		if(emptyValidation("Name", name.getText().isEmpty()) &&
				emptyValidation("Phone", phone.getText().isEmpty()) &&
				emptyValidation("DOB", dob.getEditor().getText().isEmpty()) &&
				emptyValidation("Email", email.getText().isEmpty())
				 ){

				Client client = new Client();

				client.setEmail(getEmail());
				client.setName(getName());
				client.setGender(getGender());
				client.setPhone(getPhone());
				client.setDate_birth(getDob());


			    Client save = clientService.save(client);
				saveAlert(save);


			clearFields();
			loadUserDetails();
		}


	}

	@FXML
	private void deleteUsers(ActionEvent event){
		List<Client> users = userTable.getSelectionModel().getSelectedItems();

		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Confirmation Dialog");
		alert.setHeaderText(null);
		alert.setContentText("Are you sure you want to delete selected?");
		Optional<ButtonType> action = alert.showAndWait();

		//if(action.get() == ButtonType.OK) userService.deleteInBatch(users);

		loadUserDetails();
	}

	private void clearFields() {
		name.clear();
		phone.clear();
		dob.getEditor().clear();
		rbMale.setSelected(true);
		rbFemale.setSelected(false);
		email.clear();
	}

	private void saveAlert(Client client){

		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("User saved successfully.");
		alert.setHeaderText(null);
		alert.setContentText("The user "+client.getName());
		alert.showAndWait();
	}

	private void updateAlert(Client client){

		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("User updated successfully.");
		alert.setHeaderText(null);
		//alert.setContentText("The user "+user.getFirstName()+" "+user.getLastName() +" has been updated.");
		alert.showAndWait();
	}

	private String getGenderTitle(String gender){
		return (gender.equals("Male")) ? "his" : "her";
	}

	public String getName() {
		return name.getText();
	}

	public String getPhone() {
		return phone.getText();
	}

	public LocalDate getDob() {
		return dob.getValue();
	}

	public String getGender(){
		return rbMale.isSelected() ? "Male" : "Female";
	}

	public String getEmail() {
		return email.getText();
	}




	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// Add all users into table
		userTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		loadUserDetails();
		setColumnProperties();
	}



	/*
	 *  Set All userTable column properties
	 */
	private void setColumnProperties(){
		 colDOB.setCellFactory(TextFieldTableCell.forTableColumn(new StringConverter<LocalDate>() {
			 String pattern = "yyyy-mm-dd";
			 DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(pattern);
		     @Override
		     public String toString(LocalDate date) {
		         if (date != null) {
		             return dateFormatter.format(date);
		         } else {
		             return "";
		         }
		     }

		     @Override
		     public LocalDate fromString(String string) {
		         if (string != null && !string.isEmpty()) {
		             return LocalDate.parse(string, dateFormatter);
		         } else {
		             return null;
		         }
		     }
		 }));

		colUserId.setCellValueFactory(new PropertyValueFactory<>("id"));
		colName.setCellValueFactory(new PropertyValueFactory<>("name"));
		colDOB.setCellValueFactory(new PropertyValueFactory<>("dob"));
		colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
		colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
		colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
		colEdit.setCellFactory(cellFactory);

	}

	Callback<TableColumn<Client, Boolean>, TableCell<Client, Boolean>> cellFactory =
			new Callback<TableColumn<Client, Boolean>, TableCell<Client, Boolean>>()
			{

				@Override
				public TableCell<Client, Boolean> call( final TableColumn<Client, Boolean> param)
				{
					final TableCell<Client, Boolean> cell = new TableCell<Client, Boolean>()
					{
						Image imgEdit = new Image(getClass().getResourceAsStream("/images/edit.png"));
						final Button btnEdit = new Button();

						@Override
						public void updateItem(Boolean check, boolean empty)
						{
							super.updateItem(check, empty);
							if(empty)
							{
								setGraphic(null);
								setText(null);
							}
							else{
								btnEdit.setOnAction(e ->{
									Client user = getTableView().getItems().get(getIndex());
									updateUser(user);
								});

								btnEdit.setStyle("-fx-background-color: transparent;");
								ImageView iv = new ImageView();
								iv.setImage(imgEdit);
								iv.setPreserveRatio(true);
								iv.setSmooth(true);
								iv.setCache(true);
								btnEdit.setGraphic(iv);

								setGraphic(btnEdit);
								setAlignment(Pos.CENTER);
								setText(null);
							}
						}

						private void updateUser(Client client) {
							//userId.setText(Long.toString(client.getId()));
							updateClient(client);
						}
					};
					return cell;
				}
			};



	/*
	 *  Add All users to observable list and update table
	 */
	private void loadUserDetails(){
		clientList.clear();
		clientList.addAll(clientService.list());
		System.out.println("size: "+clientList.size());
		userTable.setItems(clientList);
	}
	private void updateClient(Client client){
		System.out.println("UPDATE");
		//printPDF();
		QRCode qr = new QRCode();
		//qr.generate();
		//qr.read();
		try {
			qr.QR_PDF();
		} catch (DocumentException e) {
			e.printStackTrace();
		}
	}

	/*
	 * Validations
	 */
	private boolean validate(String field, String value, String pattern){
		if(!value.isEmpty()){
			Pattern p = Pattern.compile(pattern);
			Matcher m = p.matcher(value);
			if(m.find() && m.group().equals(value)){
				return true;
			}else{
				validationAlert(field, false);
				return false;
			}
		}else{
			validationAlert(field, true);
			return false;
		}
	}

	private boolean emptyValidation(String field, boolean empty){
		if(!empty){
			return true;
		}else{
			validationAlert(field, true);
			return false;
		}
	}

	private void validationAlert(String field, boolean empty){
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("Validation Error");
		alert.setHeaderText(null);
		if(field.equals("Role")) alert.setContentText("Please Select "+ field);
		else{
			if(empty) alert.setContentText("Please Enter "+ field);
			else alert.setContentText("Please Enter Valid "+ field);
		}
		alert.showAndWait();
	}


	public void printPDF(){
		//created PDF document instance
		Document doc = new Document();
		try
		{
           //generate a PDF at the specified location
			PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream("C:\\Users\\aadel\\Documents\\Motivation.pdf"));
			System.out.println("PDF created.");//opens the PDF
			doc.open();
			//adds paragraph to the PDF file
			doc.add(new Paragraph("If you're offered a seat on a rocket ship, don't ask what seat! Just get on."));
			//close the PDF file
			doc.close();
			//closes the writer
			writer.close();
		}
		catch (DocumentException e)
		{
			e.printStackTrace();
		}
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}

	}
}
