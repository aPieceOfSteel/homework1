package com.example.springBucks.service.impl;

import com.example.springBucks.entity.po.Coffee;
import com.example.springBucks.repository.mapper.CoffeeMapper;
import com.example.springBucks.service.CoffeeService;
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
 * CoffeeServiceImpl
 * CacheEvict(value = "coffees", allEntries = true) ：清除指定缓存 （allEntries：是否清除所有缓存项）
 * CacheEvict(value = "userCache", key = "#userId") ：清除指定key的缓存
 * CachePut：用于更新缓存，它会将方法的返回值更新到指定的缓存中
 * Cacheable(value = "coffee", key = "#id")：根据id查询缓存
 */
@Service
@Slf4j
public class CoffeeServiceImpl implements CoffeeService {

    private final CoffeeMapper coffeeMapper;

    public CoffeeServiceImpl(CoffeeMapper coffeeMapper) {
        this.coffeeMapper = coffeeMapper;
    }

    @Override
    @Transactional
    @CacheEvict(value = "coffees", allEntries = true)
    public Coffee createCoffee(Coffee coffee) {
        coffee.setCreateTime(LocalDateTime.now());
        coffee.setUpdateTime(LocalDateTime.now());
        int result = coffeeMapper.save(coffee);
        log.info("Create coffee result: {}", result);
        return coffee;
    }

    @Override
    @Transactional
    @CachePut(value = "coffee", key = "#coffee.id")
    @CacheEvict(value = "coffees", allEntries = true)
    public Coffee updateCoffee(Coffee coffee) {
        coffee.setUpdateTime(LocalDateTime.now());
        int result = coffeeMapper.update(coffee);
        log.info("Update coffee result: {}", result);
        return coffee;
    }

    @Override
    @Transactional
    @CacheEvict(value = {"coffee", "coffees"}, allEntries = true)
    public void deleteCoffee(Long id) {
        int result = coffeeMapper.deleteById(id);
        log.info("Delete coffee result: {}", result);
    }

    @Override
    @Cacheable(value = "coffee", key = "#id")
    public Coffee getCoffee(Long id) {
        log.info("Get coffee by id: {}", id);
        return coffeeMapper.findById(id);
    }

    @Override
    public List<Coffee> getCoffeesByIds(List<Long> ids) {
        log.info("Get coffees by ids: {}", ids);
        return coffeeMapper.findByIds(ids);
    }

    @Override
    @Cacheable(value = "coffees", key = "'all_' + #pageNum + '_' + #pageSize")
    public PageInfo<Coffee> getAllCoffees(int pageNum, int pageSize) {
        log.info("Get all coffees with page: {} size: {}", pageNum, pageSize);
        PageHelper.startPage(pageNum, pageSize);
        List<Coffee> coffees = coffeeMapper.findAll();
        return new PageInfo<>(coffees);
    }
}
