package com.gabriel.emplms;
import com.gabriel.emplms.model.Employee;
import com.gabriel.emplms.model.Department;
import com.gabriel.emplms.service.DepartmentService;
import com.gabriel.emplms.model.Manager;
import com.gabriel.emplms.service.ManagerService;
import com.gabriel.emplms.model.Status;
import com.gabriel.emplms.service.StatusService;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import javafx.application.Platform;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.Window;
import lombok.Setter;
import java.net.URL;
import javafx.scene.Node;
import javafx.event.ActionEvent;

import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import java.util.Locale;

public class GenericEmployeeController implements Initializable{
	@Setter
	CreateEmployeeController createEmployeeController;

	@Setter
	DeleteEmployeeController deleteEmployeeController ;

	@Setter
	EditEmployeeController editEmployeeController;

	@Setter
	ManageEmployeeController manageEmployeeController;

	@Setter
	Stage stage;

	@Setter
	Scene splashScene;

	@Setter
	Scene manageScene;

	@Setter
	public ListView<Employee> lvEmployees;

	@Setter
	public static Employee selectedItem;
	public TextField txtId;
	public TextField txtDescription;
	public TextField txtFirstName;
	public TextField txtLastName;
	public TextField txtGender;
	public ComboBox<Department> cmbDepartment;
	public TextField txtDepartmentName;
	public ComboBox<Manager> cmbManager;
	public TextField txtManagerName;
	public ComboBox<Status> cmbStatus;
	public TextField txtStatusName;
	public TextField txtJobTitle;
	public TextField txtAddress;
	public TextField txtPhoneNumber;
	public TextField txtEmail;
	public TextField txtSalary;
	public DatePicker dtHireDate;
	public DatePicker dtDateOfBirth;

	@Override
	public void initialize(URL url, ResourceBundle resourceBundle) {
		Department[] departments =  (Department[]) DepartmentService.getService().getAll();
		cmbDepartment.getItems().addAll(departments);
		Manager[] managers =  (Manager[]) ManagerService.getService().getAll();
		cmbManager.getItems().addAll(managers);
		Status[] statuss =  (Status[]) StatusService.getService().getAll();
		cmbStatus.getItems().addAll(statuss);
		init();
	}
	protected void init(){
		System.out.println("Invoked from Generic Controller");
	}
	protected Employee toObject(boolean isEdit){
		Employee employee= new Employee();
		try {
			if(isEdit) {
				employee.setId(Integer.parseInt(txtId.getText()));
			}
			employee.setDescription(txtDescription.getText());
			employee.setFirstName(txtFirstName.getText());
			employee.setLastName(txtLastName.getText());
			employee.setGender(txtGender.getText());
			Department department = cmbDepartment.getSelectionModel().getSelectedItem();
			employee.setDepartmentId(department.getId());
			employee.setDepartmentName(txtDepartmentName.getText());
			Manager manager = cmbManager.getSelectionModel().getSelectedItem();
			employee.setManagerId(manager.getId());
			employee.setManagerName(txtManagerName.getText());
			Status status = cmbStatus.getSelectionModel().getSelectedItem();
			employee.setStatusId(status.getId());
			employee.setStatusName(txtStatusName.getText());
			employee.setJobTitle(txtJobTitle.getText());
			employee.setAddress(txtAddress.getText());
			employee.setPhoneNumber(txtPhoneNumber.getText());
			employee.setEmail(txtEmail.getText());
			employee.setSalary(Double.parseDouble(txtSalary.getText()));
			employee.setHireDate(toDate(dtHireDate.getValue()));
			employee.setDateOfBirth(toDate(dtDateOfBirth.getValue()));
		}catch (Exception e){
			showErrorDialog("Error" ,e.getMessage());
		}
		return employee;
	}
	protected void setFields(String action){
		String formattedDate;
		Employee employee = GenericEmployeeController.selectedItem;
		SimpleDateFormat formatter = new SimpleDateFormat("mm/dd/yyyy", Locale.ENGLISH);
		txtId.setText(Integer.toString(employee.getId()));
		txtDescription.setText(employee.getDescription());
		txtFirstName.setText(employee.getFirstName());
		txtLastName.setText(employee.getLastName());
		txtGender.setText(employee.getGender());
		Department department = DepartmentService.getService().get(employee.getDepartmentId());
		cmbDepartment.getSelectionModel().select(department);
		if(action.equals("Create") || action.equals("Edit")){
			cmbDepartment.setVisible(true);
			txtDepartmentName.setVisible(false);
		}
		else{
			cmbDepartment.setVisible(false);
			txtDepartmentName.setVisible(true);
		}
		txtDepartmentName.setText(employee.getDepartmentName());
		Manager manager = ManagerService.getService().get(employee.getManagerId());
		cmbManager.getSelectionModel().select(manager);
		if(action.equals("Create") || action.equals("Edit")){
			cmbManager.setVisible(true);
			txtManagerName.setVisible(false);
		}
		else{
			cmbManager.setVisible(false);
			txtManagerName.setVisible(true);
		}
		txtManagerName.setText(employee.getManagerName());
		Status status = StatusService.getService().get(employee.getStatusId());
		cmbStatus.getSelectionModel().select(status);
		if(action.equals("Create") || action.equals("Edit")){
			cmbStatus.setVisible(true);
			txtStatusName.setVisible(false);
		}
		else{
			cmbStatus.setVisible(false);
			txtStatusName.setVisible(true);
		}
		txtStatusName.setText(employee.getStatusName());
		txtJobTitle.setText(employee.getJobTitle());
		txtAddress.setText(employee.getAddress());
		txtPhoneNumber.setText(employee.getPhoneNumber());
		txtEmail.setText(employee.getEmail());
		txtSalary.setText(Double.toString(employee.getSalary()));
		dtHireDate.setValue(toLocalDate(employee.getHireDate()));
		dtDateOfBirth.setValue(toLocalDate(employee.getDateOfBirth()));
	}

	protected void clearFields(String action){
		txtId.setText("");
		//txtDescription.setText("");
		//txtFirstName.setText("");
		//txtLastName.setText("");
		//txtGender.setText("");
		cmbDepartment.getSelectionModel().clearSelection();
		txtDepartmentName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbDepartment.setVisible(true);
			txtDepartmentName.setVisible(false);
		}
		else{
			cmbDepartment.setVisible(false);
			txtDepartmentName.setVisible(true);
		}
		//txtDepartmentName.setText("");
		cmbManager.getSelectionModel().clearSelection();
		txtManagerName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbManager.setVisible(true);
			txtManagerName.setVisible(false);
		}
		else{
			cmbManager.setVisible(false);
			txtManagerName.setVisible(true);
		}
		//txtManagerName.setText("");
		cmbStatus.getSelectionModel().clearSelection();
		txtStatusName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbStatus.setVisible(true);
			txtStatusName.setVisible(false);
		}
		else{
			cmbStatus.setVisible(false);
			txtStatusName.setVisible(true);
		}
		//txtStatusName.setText("");
		//txtJobTitle.setText("");
		//txtAddress.setText("");
		//txtPhoneNumber.setText("");
		//txtEmail.setText("");
		//txtSalary.setText("");
		//dtHireDate.setText("");
		//dtDateOfBirth.setText("");
	}

	protected void enableFields(boolean enable){
		txtDescription.editableProperty().set(enable);
		txtFirstName.editableProperty().set(enable);
		txtLastName.editableProperty().set(enable);
		txtGender.editableProperty().set(enable);
		cmbDepartment.editableProperty().set(enable);
		txtDepartmentName.editableProperty().set(enable);
		txtDepartmentName.editableProperty().set(enable);
		cmbManager.editableProperty().set(enable);
		txtManagerName.editableProperty().set(enable);
		txtManagerName.editableProperty().set(enable);
		cmbStatus.editableProperty().set(enable);
		txtStatusName.editableProperty().set(enable);
		txtStatusName.editableProperty().set(enable);
		txtJobTitle.editableProperty().set(enable);
		txtAddress.editableProperty().set(enable);
		txtPhoneNumber.editableProperty().set(enable);
		txtEmail.editableProperty().set(enable);
		txtSalary.editableProperty().set(enable);
		dtHireDate.editableProperty().set(enable);
		dtDateOfBirth.editableProperty().set(enable);
	}

	public int getId(){
		return Integer.parseInt(txtId.getText());
	}

	protected void showErrorDialog(String message, String expandedMessage){
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setHeaderText(message);
		alert.getDialogPane().setExpandableContent(new ScrollPane(new TextArea(expandedMessage)));
		alert.showAndWait();
	}
	public void onBack(ActionEvent actionEvent) {
		Node node = ((Node) (actionEvent.getSource()));
		Window window = node.getScene().getWindow();
		window.hide();
		stage.setScene(manageScene);
		stage.show();
	}
	public void onClose(ActionEvent actionEvent) {
		Platform.exit();
	}
	LocalDate toLocalDate(Date date){
		Instant instant = date.toInstant();
		ZoneId z = ZoneId.of("Singapore");
		ZonedDateTime zdt = instant.atZone( z );
		return zdt.toLocalDate();
	}
	protected Date toDate(LocalDate ld){
		ZoneId z = ZoneId.of("Singapore");
		ZonedDateTime zdt = ld.atStartOfDay(z);
		Instant instant  = zdt.toInstant();
		return Date.from(instant);
	}
}

