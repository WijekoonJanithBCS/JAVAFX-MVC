package controller.order;

import DB.DBConnection;
//import controller.customer.CustomerController;
import controller.item.ItemController;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Duration;
import model.Customer;
import model.Item;
import model.Order;
import model.OrderDetail;
import model.TM.cartTM;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class OrderFormController implements Initializable {

    @FXML
    private ComboBox cmbCustomerId;

    @FXML
    private ComboBox cmbItemCode;

    @FXML
    private TableColumn colDescription;

    @FXML
    private TableColumn colItemCode;

    @FXML
    private TableColumn colQty;

    @FXML
    private TableColumn colTotal;

    @FXML
    private TableColumn colUnitprice;

    @FXML
    private Label dateSetting;

    @FXML
    private Label iblNetTotal;

    @FXML
    private Label lblDate;

    @FXML
    private TextField lblOrderId;

    @FXML
    private Label lblTime;

    @FXML
    private TextField lblqtyAmount;

    @FXML
    private TextField setAddress;

    @FXML
    private TextField setCustomerName;

    @FXML
    private TextField setDescription;

    @FXML
    private TextField setStock;

    @FXML
    private TextField setUnitprice;

    @FXML
    private TableView tblCart;

    @FXML

    ObservableList<cartTM> cartTMS = FXCollections.observableArrayList();
    public void addToCartOnAction(ActionEvent event) {


        String ItemCode = cmbItemCode.getValue().toString();
        String description = setDescription.getText();
        Integer qty = Integer.parseInt(setStock.getText());
        Double unitPrice = Double.parseDouble(setUnitprice.getText());
        Double total = qty * unitPrice;

        new cartTM(ItemCode,description,qty,unitPrice,total);
        cartTMS.add(new cartTM(ItemCode, description, qty, unitPrice, total));
        tblCart.setItems(cartTMS);

        calcNetTotal();

    }
    private void calcNetTotal(){
        Double netTotal=0.0;
        for(cartTM tm : cartTMS){
            netTotal=netTotal+ tm.getTotal();
        }
        iblNetTotal.setText(netTotal.toString());

    }

    @FXML
    void placeOrderOnAction(ActionEvent actionEvent) {
        String orderId=lblOrderId.getText();
        String date=lblDate.getText();
        String customerId=cmbCustomerId.getValue().toString();
        ArrayList<OrderDetail> orderDetails = new ArrayList<>();

        cartTMS.forEach(cartTM -> {
            orderDetails.add(
                    new OrderDetail(
                            orderId,
                            cartTM.getItemCode(),
                            cartTM.getQty(),
                            cartTM.getUnitPrice()
                    )
            );

        });
        Order order = new Order(orderId, date, customerId, orderDetails);
        boolean b = false;
        try {
            b = new OrderController().placeOrder(order);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if(b){
            new Alert(Alert.AlertType.INFORMATION,"ORDER IS PLACED").show();
        }
        else{
            new Alert(Alert.AlertType.ERROR,"ORDER NOT PLACED").show();
        }
    }
    private void setDateAndTime(){
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String format = simpleDateFormat.format(date);
        lblDate.setText(format);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO,e ->{
                    LocalTime now = LocalTime.now();
                    lblTime.setText(now.getHour()+":"+now.getMinute()+":"+now.getSecond());
                }),
                new KeyFrame(Duration.seconds(1))
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitprice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        setDateAndTime();
        //loadCustomerIds();
        loadItemCodes();


        cmbCustomerId.getSelectionModel().selectedItemProperty().addListener(((observable, oldValue, newValue) -> {
            if(newValue!=null){
                searchCustomerData(newValue.toString());
            }
        }));
        cmbItemCode.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue!=null){
                searchItemData(newValue.toString());
            }
        });
    }

    private void loadItemCodes() {
        cmbItemCode.setItems(new ItemController().getItemCodes());
    }

    private void searchItemData(String code) {
        Item item = new ItemController().searchItem(code);
        setDescription.setText(item.getDescription().toString());
        setStock.setText(item.getStock().toString());
        setUnitprice.setText(item.getUnitPrice().toString());
    }

    private void searchCustomerData(String newValue) {
        /*Customer customer = new CustomerController().searchCustomer(newValue);
        //System.out.println(customer);
        setCustomerName.setText(customer.getName());
        setAddress.setText(customer.getAddress());*/
    }

    /*private void loadCustomerIds(){
        CustomerController customerController = new CustomerController();
        ObservableList<String> customerIds = FXCollections.observableArrayList();
        List<Customer> all = customerController.getAll();
        all.forEach(customer -> {
            customerIds.add(customer.getId());
        });
        cmbCustomerId.setItems(customerIds);
    }*/

    public void btnCommitOnAction(ActionEvent actionEvent) throws SQLException {

            Connection connection = DBConnection.getInstance().getConnection();
            connection.commit();
    }
}
