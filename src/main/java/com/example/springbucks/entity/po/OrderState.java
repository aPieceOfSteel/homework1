package com.example.springbucks.entity.po;

import lombok.Getter;

/**
 * OrderState
 */
@Getter
public enum OrderState {
    INIT(0, "订单已创建，等待用户支付"),
    PAID(1, "用户已完成支付"),
    BREWING(2, "备货中"),
    BREWED(3, "备货完成"),
    TAKEN(4, "已取餐"),
    CANCELLED(5, "取消订单");

    // 状态码值
    private int num;

    // 状态描述
    private String description;

    OrderState(int num, String description) {
        this.num = num;
        this.description = description;
    }
}
