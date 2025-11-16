package com.example.springbucks.repository.mapper;

import com.example.springbucks.entity.po.Coffee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * CoffeeMapper
 */
@Mapper
public interface CoffeeMapper {

    /**
     * 新增
     *
     * @param coffee coffee
     * @return int
     */
    int save(Coffee coffee);

    /**
     * 修改
     *
     * @param coffee coffee
     * @return int
     */
    int update(Coffee coffee);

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
     * @return Coffee
     */
    Coffee findById(Long id);

    /**
     * 查询
     *
     * @param ids ids
     * @return List
     */
    List<Coffee> findByIds(@Param("ids") List<Long> ids);

    /**
     * 查询
     *
     * @return List
     */
    List<Coffee> findAll();
}
