package com.example.springbucks.service;

import com.example.springbucks.entity.po.Order;
import com.example.springbucks.entity.po.OrderState;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * OrderService
 */
public interface OrderService {

    /**
     * 新增
     *
     * @param customer customer
     * @param coffeeIds coffeeIds
     * @return Order
     */
    Order createOrder(String customer, List<Long> coffeeIds);

    /**
     * 修改
     *
     * @param order order
     * @return Order
     */
    Order updateOrder(Order order);

    /**
     * 删除
     *
     * @param id id
     */
    void deleteOrder(Long id);

    /**
     * 查询
     *
     * @param id id
     * @return Order
     */
    Order getOrder(Long id);

    /**
     * 查询
     *
     * @param ids ids
     * @return List
     */
    List<Order> getOrdersByIds(List<Long> ids);

    /**
     * 查询
     *
     * @param pageNum pageNum
     * @param pageSize pageSize
     * @return PageInfo
     */
    PageInfo<Order> getAllOrders(int pageNum, int pageSize);

    /**
     * 更新
     *
     * @param orderId orderId
     * @param state state
     * @return Order
     */
    Order updateOrderState(Long orderId, OrderState state);
}
