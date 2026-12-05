package controller.customer;

import DB.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;
import service.BoFactory;
import service.custom.CustomerBo;
import service.custom.Impl.CustomerBoImpl;
import util.BoType;

import java.sql.*;
import java.util.ArrayList;

public class CustomerFormController {


    public TableView tblCustomers;
    @FXML
    private TextField txtSalary;
    @FXML
    private TableColumn colAddress;

    @FXML
    private TableColumn colId;

    @FXML
    private TableColumn colName;

    @FXML
    private TableColumn colSalary;




    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;

    CustomerBo customerBo = BoFactory.getInstance().getBoType(BoType.CUSTOMER);

    @FXML
    void bnSearchOnAction(ActionEvent event) {

    }

    @FXML
    void btnAddOnAction(ActionEvent event) {

        boolean isCustomerAdd = customerBo.addCustomer(
                new Customer(
                        txtId.getText(),
                        txtName.getText(),
                        txtAddress.getText(),
                        Double.parseDouble(txtSalary.getText())
                )
        );
        if(isCustomerAdd){
            new Alert(Alert.AlertType.INFORMATION,"customer added").show();
        }
        else {
            new Alert(Alert.AlertType.ERROR,"customer not added").show();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnReloadOnAction(ActionEvent event) {
        loadtable();
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

    }
    private void loadtable(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));


        ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();


        /*//CustomerController customerController = new CustomerController();
        new CustomerController().getAll().forEach(customer -> {
            customerObservableList.add(customer);
        });
        tblCustomers.setItems(customerObservableList);*/
    }

}
