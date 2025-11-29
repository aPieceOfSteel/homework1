package com.example.springBucks;

import com.example.springBucks.entity.po.Coffee;
import com.example.springBucks.entity.po.Order;
import com.example.springBucks.entity.po.OrderState;
import com.example.springBucks.service.CoffeeService;
import com.example.springBucks.service.OrderService;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class SpringBucksApplicationTests {

    @Autowired
    private CoffeeService coffeeService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    void contextLoads() {
        assertNotNull(coffeeService);
        assertNotNull(orderService);
        assertNotNull(redisTemplate);
    }

    @Test
    @Transactional
    void testCoffeeService() {
        // 创建咖啡
        Coffee coffee = Coffee.builder()
                .name("Americano")
                .price(new BigDecimal("22.50"))
                .build();
        Coffee createdCoffee = coffeeService.createCoffee(coffee);
        assertNotNull(createdCoffee.getId());
        log.info("Created coffee: {}", createdCoffee);

        // 获取咖啡
        Coffee foundCoffee = coffeeService.getCoffee(createdCoffee.getId());
        assertNotNull(foundCoffee);
        assertEquals("Americano", foundCoffee.getName());
        assertEquals(new BigDecimal("22.50"), foundCoffee.getPrice());
        log.info("Found coffee: {}", foundCoffee);

        // 更新咖啡
        foundCoffee.setName("Americano Updated");
        foundCoffee.setPrice(new BigDecimal("24.50"));
        Coffee updatedCoffee = coffeeService.updateCoffee(foundCoffee);
        assertEquals("Americano Updated", updatedCoffee.getName());
        assertEquals(new BigDecimal("24.50"), updatedCoffee.getPrice());
        log.info("Updated coffee: {}", updatedCoffee);

        // 批量查询
        List<Coffee> coffees = coffeeService.getCoffeesByIds(Arrays.asList(1L, 2L, createdCoffee.getId()));
        assertEquals(3, coffees.size());
        log.info("Found coffees: {}", coffees);

        // 分页查询
        PageInfo<Coffee> pageInfo = coffeeService.getAllCoffees(1, 5);
        assertEquals(6, pageInfo.getTotal()); // 5 initial + 1 created
        log.info("Page info: {}", pageInfo);

        // 删除咖啡
        coffeeService.deleteCoffee(createdCoffee.getId());
        Coffee deletedCoffee = coffeeService.getCoffee(createdCoffee.getId());
        assertNull(deletedCoffee);
        log.info("Deleted coffee with id: {}", createdCoffee.getId());
    }

    @Test
    @Transactional
    void testOrderService() {
        // 创建订单
        List<Long> coffeeIds = Arrays.asList(1L, 2L, 3L);
        Order order = orderService.createOrder("John Doe", coffeeIds);
        assertNotNull(order.getId());
        assertEquals(OrderState.INIT.ordinal(), order.getState());
        assertEquals(3, order.getItems().size());
        log.info("Created order: {}", order);

        // 获取订单
        Order foundOrder = orderService.getOrder(order.getId());
        assertNotNull(foundOrder);
        assertEquals("John Doe", foundOrder.getCustomer());
        assertEquals(3, foundOrder.getItems().size());
        log.info("Found order: {}", foundOrder);

        // 更新订单状态
        Order paidOrder = orderService.updateOrderState(order.getId(), OrderState.PAID);
        assertEquals(OrderState.PAID.ordinal(), paidOrder.getState());
        log.info("Updated order state to PAID: {}", paidOrder);

        // 批量查询
        List<Order> orders = orderService.getOrdersByIds(Arrays.asList(order.getId()));
        assertEquals(1, orders.size());
        log.info("Found orders: {}", orders);

        // 分页查询
        PageInfo<Order> pageInfo = orderService.getAllOrders(1, 5);
        assertEquals(1, pageInfo.getTotal());
        log.info("Page info: {}", pageInfo);

        // 删除订单
        orderService.deleteOrder(order.getId());
        Order deletedOrder = orderService.getOrder(order.getId());
        assertNull(deletedOrder);
        log.info("Deleted order with id: {}", order.getId());
    }

    @Test
    void testRedisCache() {
        // 第一次查询，应该从数据库获取
        Coffee coffee1 = coffeeService.getCoffee(1L);
        assertNotNull(coffee1);
        log.info("First get coffee 1: {}", coffee1);

        // 第二次查询，应该从缓存获取
        Coffee coffee2 = coffeeService.getCoffee(1L);
        assertNotNull(coffee2);
        assertEquals(coffee1, coffee2);
        log.info("Second get coffee 1: {}", coffee2);

        // 验证缓存中存在
        Boolean exists = redisTemplate.hasKey("coffee::1");
        assertTrue(exists);
        log.info("Coffee 1 exists in Redis cache: {}", exists);

        // 更新咖啡，缓存应该被更新
        coffee1.setName("Espresso Updated");
        Coffee updatedCoffee = coffeeService.updateCoffee(coffee1);
        log.info("Updated coffee 1: {}", updatedCoffee);

        // 从缓存获取更新后的咖啡
        Coffee cachedCoffee = coffeeService.getCoffee(1L);
        assertEquals("Espresso Updated", cachedCoffee.getName());
        log.info("Cached coffee 1 after update: {}", cachedCoffee);

        // 删除咖啡，缓存应该被清除
        coffeeService.deleteCoffee(1L);
        Boolean existsAfterDelete = redisTemplate.hasKey("coffee::1");
        assertFalse(existsAfterDelete);
        log.info("Coffee 1 exists in Redis cache after delete: {}", existsAfterDelete);
    }
}
