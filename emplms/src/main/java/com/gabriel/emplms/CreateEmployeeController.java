package com.gabriel.emplms;
import com.gabriel.emplms.model.Employee;
import com.gabriel.emplms.service.EmployeeService;
import com.gabriel.emplms.model.Department;
import com.gabriel.emplms.service.DepartmentService;
import com.gabriel.emplms.model.Manager;
import com.gabriel.emplms.service.ManagerService;
import com.gabriel.emplms.model.Status;
import com.gabriel.emplms.service.StatusService;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Window;
import javafx.scene.image.ImageView;

public class CreateEmployeeController extends GenericEmployeeController {
	public ImageView imgEmployee;
	@Override
	public void init() {
		Department[] departments =  (Department[]) DepartmentService.getService().getAll();
		cmbDepartment.getItems().addAll(departments);
		Manager[] managers =  (Manager[]) ManagerService.getService().getAll();
		cmbManager.getItems().addAll(managers);
		Status[] statuss =  (Status[]) StatusService.getService().getAll();
		cmbStatus.getItems().addAll(statuss);
		clearFields("Edit");
		enableFields(true);
	}
	public void onSubmit(ActionEvent actionEvent) {
		try {
			Employee employee = toObject(true);
			Employee newEmployee = EmployeeService.getService().create(employee);
			Node node = ((Node) (actionEvent.getSource()));
			Window window = node.getScene().getWindow();
			window.hide();
			stage.setTitle("Manage Employee");
			stage.setScene(manageScene);
			stage.show();
		}
		catch (Exception e){
			showErrorDialog("Error encountered creating employee", e.getMessage());
		}
	}
	public void onClose(ActionEvent actionEvent) {
		super.onClose(actionEvent);
	}
}
