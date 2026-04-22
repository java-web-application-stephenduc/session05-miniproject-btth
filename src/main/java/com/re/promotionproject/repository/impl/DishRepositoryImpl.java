package com.re.promotionproject.repository.impl;

import com.re.promotionproject.model.Dish;
import com.re.promotionproject.repository.DishRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DishRepositoryImpl implements DishRepository {
    private List<Dish> dishes;

    public DishRepositoryImpl() {
        dishes = new ArrayList<>();
        dishes.add(new Dish(1L, "Phở Bò Kobe", 150000.0, 25));
        dishes.add(new Dish(2L, "Gà Rán Phần Lớn", 80000.0, 10));
        dishes.add(new Dish(3L, "Bún Chả Hà Nội", 50000.0, 0));
        dishes.add(new Dish(4L, "Sinh Tố Bơ Xanh", 35000.0, 50));
        dishes.add(new Dish(5L, "Lẩu Thái Seafood", 350000.0, 15));
    }

    @Override
    public List<Dish> findAll() {
        return dishes;
    }
}
