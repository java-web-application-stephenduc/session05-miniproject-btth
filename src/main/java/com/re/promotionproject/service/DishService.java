package com.re.promotionproject.service;

import com.re.promotionproject.model.Dish;
import com.re.promotionproject.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }


    public List<Dish> getPromotionalDishes() {
        return dishRepository.findAll().stream()
                .filter(Objects::nonNull)
                .filter(dish -> dish.getDiscountPercent() > 0 && dish.getDiscountPercent() <= 100) // Xử lý Edge Case: % giảm giá lỗi
                .filter(dish -> dish.getOriginalPrice() > 0)
                .map(dish -> {
                    double discountAmount = dish.getOriginalPrice() * (dish.getDiscountPercent() / 100.0);
                    double finalPrice = Math.max(0, dish.getOriginalPrice() - discountAmount);
                    dish.setDiscountedPrice(finalPrice);
                    return dish;
                })
                .collect(Collectors.toList());
    }
}
