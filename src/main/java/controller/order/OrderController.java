package controller.order;

import DB.DBConnection;
import controller.item.ItemController;
import model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderController {
    public boolean placeOrder(Order order) throws SQLException {
        Connection connection= DBConnection.getInstance().getConnection();

        String SQL="INSERT INTO orders VALUES (?,?,?)";


            try {

                connection.setAutoCommit(false);
                PreparedStatement psTm = connection.prepareStatement(SQL);
                psTm.setObject(1,order.getId());
                psTm.setObject(2,order.getDate());
                psTm.setObject(3,order.getCustomerId());
                boolean isOrderAdd = psTm.executeUpdate() > 0;
                if(isOrderAdd){
                    boolean isOrderDetailAdd = new OrderDetailController().addOrderDetail(order.getOrderDetail());
                    if(isOrderDetailAdd){
                        boolean isUpdatestock = new ItemController().updateStock(order.getOrderDetail());
                        if(isUpdatestock){
                            connection.commit();
                            return true;
                        }
                    }

                }
            }
            finally {
                connection.setAutoCommit(true);
            }


        connection.rollback();
        return false;
    }
}
