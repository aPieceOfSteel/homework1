package com.example.springBucks.controller;

import com.example.springBucks.entity.po.Order;
import com.example.springBucks.entity.po.OrderState;
import com.example.springBucks.service.OrderService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * OrderController
 */
@RestController
@RequestMapping("/orders")
@Slf4j
@Tag(name = "OrderController", description = "订单管理接口")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * 创建订单信息
     *
     * @param customer customer
     * @param coffeeIds coffeeIds
     * @return ResponseEntity
     */
    @PostMapping
    @Operation(summary = "创建订单")
    public ResponseEntity<Order> createOrder(
            @RequestParam String customer,
            @RequestParam List<Long> coffeeIds) {
        Order order = orderService.createOrder(customer, coffeeIds);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    /**
     * 更新订单
     *
     * @param id id
     * @param order order
     * @return ResponseEntity
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新订单")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @RequestBody Order order) {
        order.setId(id);
        Order updatedOrder = orderService.updateOrder(order);
        return ResponseEntity.ok(updatedOrder);
    }

    /**
     * 根据id删除订单
     *
     * @param id id
     * @return ResponseEntity
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "根据id删除订单")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 根据id获取订单
     *
     * @param id id
     * @return ResponseEntity
     */
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_XML_VALUE)
    @Operation(summary = "根据id获取订单")
    public ResponseEntity<XmlResponse<Order>> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        // 处理响应为xml格式
        XmlResponse<Order> response = new XmlResponse<>();
        response.setData(order);
        return ResponseEntity.ok(response);
    }

    /**
     * 根据id批量获取订单
     *
     * @param ids ids
     * @return ResponseEntity
     */
    @RequestMapping(value = "/batch", method = RequestMethod.GET, produces = MediaType.APPLICATION_XML_VALUE)
    @Operation(summary = "根据id批量获取订单")
    public ResponseEntity<XmlResponse<Order>> getOrdersByIds(@RequestParam List<Long> ids) {
        List<Order> orders = orderService.getOrdersByIds(ids);
        // 处理响应为xml格式
        XmlResponse<Order> response = new XmlResponse<>();
        response.setDataList(orders);
        return ResponseEntity.ok(response);
    }

    /**
     * 获取所有订单
     *
     * @param pageNum pageNum
     * @param pageSize pageSize
     * @return ResponseEntity
     */
    @RequestMapping(method = RequestMethod.GET, produces = MediaType.APPLICATION_XML_VALUE)
    @Operation(summary = "获取所有订单")
    public ResponseEntity<XmlResponse<Order>> getAllOrders(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageInfo<Order> pageInfo = orderService.getAllOrders(pageNum, pageSize);
        // 处理响应为xml格式
        XmlResponse<Order> response = new XmlResponse<>();
        response.setTotal(pageInfo.getTotal());
        response.setPages(pageInfo.getPages());
        response.setDataList(pageInfo.getList());
        return ResponseEntity.ok(response);
    }

    /**
     * 更新订单状态
     *
     * @param id id
     * @param state state
     * @return ResponseEntity
     */
    @PutMapping("/{id}/state")
    @Operation(summary = "更新订单状态")
    public ResponseEntity<Order> updateOrderState(
            @PathVariable Long id,
            @RequestParam OrderState state) {
        Order order = orderService.updateOrderState(id, state);
        return ResponseEntity.ok(order);
    }
}
