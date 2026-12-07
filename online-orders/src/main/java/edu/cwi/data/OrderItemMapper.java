
package edu.cwi.data;

import org.apache.ibatis.annotations.*;
import java.util.List;

public interface OrderItemMapper {

    // Get all items belonging to an order
    @Select("SELECT order_item_id AS id, order_id, item_name, " +
            "item_description, item_price, quantity, total " +
            "FROM order_items WHERE order_id = #{orderId}")
    List<OrderItem> getOrderItems(int orderId);


    // Get one order item using its ID
    @Select("SELECT order_item_id AS id, order_id, item_name, " +
            "item_description, item_price, quantity, total " +
            "FROM order_items WHERE order_item_id = #{id}")
    OrderItem getById(int id);


    // Insert a new order item
    @Insert("INSERT INTO order_items " +
            "(order_id, item_name, item_description, item_price, quantity, total) " +
            "VALUES " +
            "(#{orderId}, #{itemName}, #{itemDescription}, " +
            "#{itemPrice}, #{quantity}, #{total})")
    @Options(useGeneratedKeys = true, keyProperty = "id",
             keyColumn = "order_item_id")
    int insert(OrderItem orderItem);


    // Delete an order item
    @Delete("DELETE FROM order_items WHERE order_item_id = #{id}")
    int delete(int id);

}
