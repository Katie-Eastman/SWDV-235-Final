package edu.cwi.data;

import org.apache.ibatis.annotations.*;
import java.util.List;

public interface OrderItemMapper {

    @Select("SELECT order_item_id AS id, order_id, item_name, " +
            "item_description, item_price, quantity, total " +
            "FROM order_items WHERE order_id = #{orderId}")
    List<OrderItem> getOrderItems(int orderId);


    @Insert("INSERT INTO order_items " +
            "(order_id, item_name, item_description, item_price, quantity, total) " +
            "VALUES " +
            "(#{orderId}, #{itemName}, #{itemDescription}, " +
            "#{itemPrice}, #{quantity}, #{total})")
    @Options(useGeneratedKeys = true, keyProperty = "id",
             keyColumn = "order_item_id")
    @Select("SELECT order_item_id AS id, order_id, item_name, " +
            "item_description, item_price, quantity, total " +
            "FROM order_items WHERE order_item_id = #{id}")
    OrderItem getById(int id);
    int insert(OrderItem orderItem);


    @Delete("DELETE FROM order_items WHERE order_item_id = #{id}")
    int delete(int id);

}