package edu.cwi.data;

import org.apache.ibatis.annotations.*;
import java.util.List;

public interface OrderMapper {

    // Get all orders belonging to a user
    @Select("SELECT order_id AS id, user_id, order_date, total_amount " +
            "FROM orders WHERE user_id = #{userId}")
    List<Order> getUserOrders(int userId);

    // Get one order
    @Select("SELECT order_id AS id, user_id, order_date, total_amount " +
            "FROM orders WHERE order_id = #{id}")
    Order getOrder(int id);

    // Create an order
    @Insert("INSERT INTO orders (user_id, total_amount) " +
            "VALUES (#{userId}, #{totalAmount})")
    @Options(useGeneratedKeys = true, keyProperty = "id",
             keyColumn = "order_id")
    int insert(Order order);

    // Add an item amount to the order total
    @Update("UPDATE orders SET total_amount = total_amount + #{amount} " +
            "WHERE order_id = #{orderId}")
    int addToTotal(@Param("orderId") int orderId,
                   @Param("amount") java.math.BigDecimal amount);

    // Subtract a deleted item's amount from the order total
    @Update("UPDATE orders SET total_amount = total_amount - #{amount} " +
            "WHERE order_id = #{orderId}")
    int subtractFromTotal(@Param("orderId") int orderId,
                          @Param("amount") java.math.BigDecimal amount);
}
