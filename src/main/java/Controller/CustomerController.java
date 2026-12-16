package Controller;

import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CustomerModel;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnReload;

    @FXML
    private Label lblCustomerForm;

    @FXML
    private TableColumn tblCityCol;

    @FXML
    private TableView tblCustomer;

    @FXML
    private TableColumn tblIdCol;

    @FXML
    private TableColumn tblNameCol;

    @FXML
    private TableColumn tblSalaryCol;

    @FXML
    private JFXTextField txtId;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtSalary;

    @FXML
    void AddBtnOnAction(ActionEvent event) {

    }

    @FXML
    void ReloadBtnOnAction(ActionEvent event) {
        try {
            tblIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
            tblNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
            tblCityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
            tblSalaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ThogaKade", "root", "12345");
            System.out.println("connection : "+connection);

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM Customer");

            System.out.println(resultSet);

            ArrayList<CustomerModel> customerModelArrayList = new ArrayList<>();

            while (resultSet.next()){
                customerModelArrayList.add(
                        new CustomerModel(
                                resultSet.getString(1),
                                resultSet.getString(2),
                                resultSet.getString(3),
                                resultSet.getDouble(4)
                        )
                );
            }

            tblCustomer.setItems(FXCollections.observableArrayList(customerModelArrayList));





        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ReloadBtnOnAction(new ActionEvent());
    }
}
