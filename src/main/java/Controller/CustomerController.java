package Controller;

import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.*;
import java.util.ArrayList;

public class CustomerController {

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
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ThogaKade", "root", "12345");
            System.out.println("connection : "+connection);

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM Customer");

            System.out.println(resultSet);



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
