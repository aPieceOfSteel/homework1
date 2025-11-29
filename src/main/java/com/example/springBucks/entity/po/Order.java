package com.example.springBucks.entity.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Order
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;  // 添加序列化版本号
    private Long id;
    private String customer;
    private List<Coffee> items;
    private Integer state;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
