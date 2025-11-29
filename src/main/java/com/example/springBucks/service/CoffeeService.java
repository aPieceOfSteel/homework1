package com.example.springBucks.service;

import com.example.springBucks.entity.po.Coffee;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * CoffeeService
 */
public interface CoffeeService {

    /**
     * 新增
     *
     * @param coffee coffee
     * @return Coffee
     */
    Coffee createCoffee(Coffee coffee);

    /**
     * 修改
     *
     * @param coffee coffee
     * @return Coffee
     */
    Coffee updateCoffee(Coffee coffee);

    /**
     * 删除
     *
     * @param id id
     */
    void deleteCoffee(Long id);

    /**
     * 查询
     *
     * @param id id
     * @return Coffee
     */
    Coffee getCoffee(Long id);

    /**
     * 查询
     *
     * @param ids ids
     * @return List
     */
    List<Coffee> getCoffeesByIds(List<Long> ids);

    /**
     * 查询
     *
     * @param pageNum pageNum
     * @param pageSize pageSize
     * @return PageInfo
     */
    PageInfo<Coffee> getAllCoffees(int pageNum, int pageSize);
}
