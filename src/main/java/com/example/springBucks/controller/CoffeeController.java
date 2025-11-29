package com.example.springBucks.controller;

import com.example.springBucks.entity.po.Coffee;
import com.example.springBucks.service.CoffeeService;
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
 * CoffeeController
 */
@RestController
@RequestMapping("/coffees")
@Slf4j
@Tag(name = "CoffeeController", description = "咖啡管理接口")
public class CoffeeController {

    private final CoffeeService coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    /**
     * 创建咖啡
     *
     * @param coffee coffee
     * @return ResponseEntity
     */
    @PostMapping
    @Operation(summary = "创建咖啡")
    public ResponseEntity<Coffee> createCoffee(@RequestBody Coffee coffee) {
        Coffee createdCoffee = coffeeService.createCoffee(coffee);
        return new ResponseEntity<>(createdCoffee, HttpStatus.CREATED);
    }

    /**
     * 更新咖啡
     *
     * @param id id
     * @param coffee coffee
     * @return ResponseEntity
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新咖啡")
    public ResponseEntity<Coffee> updateCoffee(@PathVariable Long id, @RequestBody Coffee coffee) {
        coffee.setId(id);
        Coffee updatedCoffee = coffeeService.updateCoffee(coffee);
        return ResponseEntity.ok(updatedCoffee);
    }

    /**
     * 根据id删除咖啡
     *
     * @param id id
     * @return ResponseEntity
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "根据id删除咖啡")
    public ResponseEntity<Void> deleteCoffee(@PathVariable Long id) {
        coffeeService.deleteCoffee(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 根据id获取咖啡
     *
     * @param id id
     * @return ResponseEntity
     */
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "根据id获取咖啡")
    public ResponseEntity<Coffee> getCoffee(@PathVariable Long id) {
        Coffee coffee = coffeeService.getCoffee(id);
        return ResponseEntity.ok(coffee);
    }

    /**
     * 根据id批量获取咖啡
     *
     * @param ids ids
     * @return ResponseEntity
     */
    @RequestMapping(value = "/batch", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "根据id批量获取咖啡")
    public ResponseEntity<List<Coffee>> getCoffeesByIds(@RequestParam List<Long> ids) {
        List<Coffee> coffees = coffeeService.getCoffeesByIds(ids);
        return ResponseEntity.ok(coffees);
    }

    /**
     * 获取所有咖啡
     *
     * @param pageNum pageNum
     * @param pageSize pageSize
     * @return ResponseEntity
     */
    @RequestMapping(method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "获取所有咖啡")
    public ResponseEntity<PageInfo<Coffee>> getAllCoffees(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageInfo<Coffee> pageInfo = coffeeService.getAllCoffees(pageNum, pageSize);
        return ResponseEntity.ok(pageInfo);
    }
}
