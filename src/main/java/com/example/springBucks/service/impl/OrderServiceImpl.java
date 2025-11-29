package com.example.springBucks.service.impl;

import com.example.springBucks.entity.po.Coffee;
import com.example.springBucks.entity.po.Order;
import com.example.springBucks.entity.po.OrderState;
import com.example.springBucks.repository.mapper.CoffeeMapper;
import com.example.springBucks.repository.mapper.OrderMapper;
import com.example.springBucks.service.OrderService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * OrderServiceImpl
 * CacheEvict(value = "coffees", allEntries = true) ：清除指定缓存 （allEntries：是否清除所有缓存项）
 * CacheEvict(value = "userCache", key = "#userId") ：清除指定key的缓存
 * CachePut：用于更新缓存，它会将方法的返回值更新到指定的缓存中
 * Cacheable(value = "coffee", key = "#id")：根据id查询缓存
 */
@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final OrderMapper orderMapper;
    private final CoffeeMapper coffeeMapper;

    public OrderServiceImpl(OrderMapper orderMapper, CoffeeMapper coffeeMapper) {
        this.orderMapper = orderMapper;
        this.coffeeMapper = coffeeMapper;
    }

    @Override
    @Transactional
    @CacheEvict(value = "orders", allEntries = true)
    public Order createOrder(String customer, List<Long> coffeeIds) {
        List<Coffee> coffees = coffeeMapper.findByIds(coffeeIds);
        log.info("Create order for customer: {}, coffees: {}", customer, coffees);

        Order order = Order.builder()
                .customer(customer)
                .items(coffees)
                .state(OrderState.INIT.ordinal())
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        int result = orderMapper.save(order);
        log.info("Save order result: {}", result);

        if (result > 0) {
            result = orderMapper.insertOrderCoffee(order.getId(), coffeeIds);
            log.info("Insert order-coffee result: {}", result);
        }

        return order;
    }

    @Override
    @Transactional
    @CachePut(value = "order", key = "#order.id")
    @CacheEvict(value = "orders", allEntries = true)
    public Order updateOrder(Order order) {
        order.setUpdateTime(LocalDateTime.now());
        int result = orderMapper.update(order);
        log.info("Update order result: {}", result);
        return order;
    }

    @Override
    @Transactional
    @CacheEvict(value = {"order", "orders"}, allEntries = true)
    public void deleteOrder(Long id) {
        int result = orderMapper.deleteOrderCoffee(id);
        log.info("Delete order-coffee result: {}", result);

        result = orderMapper.deleteById(id);
        log.info("Delete order result: {}", result);
    }

    @Override
    @Cacheable(value = "order", key = "#id")
    public Order getOrder(Long id) {
        log.info("Get order by id: {}", id);
        return orderMapper.findById(id);
    }

    @Override
    public List<Order> getOrdersByIds(List<Long> ids) {
        log.info("Get orders by ids: {}", ids);
        return orderMapper.findByIds(ids);
    }

    @Override
    @Cacheable(value = "orders", key = "'all_' + #pageNum + '_' + #pageSize")
    public PageInfo<Order> getAllOrders(int pageNum, int pageSize) {
        log.info("Get all orders with page: {} size: {}", pageNum, pageSize);
        PageHelper.startPage(pageNum, pageSize);
        List<Order> orders = orderMapper.findAll();
        return new PageInfo<>(orders);
    }

    @Override
    @Transactional
    @CachePut(value = "order", key = "#orderId")
    @CacheEvict(value = "orders", allEntries = true)
    public Order updateOrderState(Long orderId, OrderState state) {
        Order order = orderMapper.findById(orderId);
        if (order == null) {
            log.error("Order not found with id: {}", orderId);
            throw new RuntimeException("Order not found");
        }

        order.setState(state.ordinal());
        order.setUpdateTime(LocalDateTime.now());
        int result = orderMapper.update(order);
        log.info("Update order state result: {}", result);

        return order;
    }
}
