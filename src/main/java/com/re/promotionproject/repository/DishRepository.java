package com.re.promotionproject.repository;

import com.re.promotionproject.model.Dish;
import java.util.List;

public interface DishRepository {
    List<Dish> findAll();
}
