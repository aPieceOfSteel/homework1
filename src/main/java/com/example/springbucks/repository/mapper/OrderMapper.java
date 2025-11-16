package com.example.springbucks.repository.mapper;

import com.example.springbucks.entity.po.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * OrderMapper
 */
@Mapper
public interface OrderMapper {

    /**
     * 新增
     *
     * @param order order
     * @return int
     */
    int save(Order order);

    /**
     * 修改
     *
     * @param order order
     * @return int
     */
    int update(Order order);

    /**
     * 删除
     *
     * @param id id
     * @return int
     */
    int deleteById(Long id);

    /**
     * 查询
     *
     * @param id id
     * @return Order
     */
    Order findById(Long id);

    /**
     * 查询
     *
     * @param ids ids
     * @return List
     */
    List<Order> findByIds(@Param("ids") List<Long> ids);

    /**
     * 查询
     *
     * @return List
     */
    List<Order> findAll();

    /**
     * 新增
     *
     * @param orderId orderId
     * @param coffeeIds coffeeIds
     * @return int
     */
    int insertOrderCoffee(@Param("orderId") Long orderId, @Param("coffeeIds") List<Long> coffeeIds);

    /**
     * 删除
     *
     * @param orderId orderId
     * @return int
     */
    int deleteOrderCoffee(Long orderId);
}
