package com.re.bai2.service;

import com.re.bai2.common.Dish;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    public List<Dish> getAllDishes(){
        List<Dish> dishes = new ArrayList<>();

        dishes.add(new Dish(1L, "Cơm chiên hải sản", new BigDecimal("75000"), true));
        dishes.add(new Dish(2L, "Bò lúc lắc", new BigDecimal("120000"), true));
        dishes.add(new Dish(3L, "Cá hồi nướng", new BigDecimal("180000"), false));
        dishes.add(new Dish(4L, "Salad rau củ", new BigDecimal("55000"), true));
        return dishes;
    }
}
