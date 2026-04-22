package com.re.promotionproject.controller;

import com.re.promotionproject.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class PromotionController {

    private final DishService dishService;

    public PromotionController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/promotions")
    public String showPromotions(Model model) {
        model.addAttribute("dishes", dishService.getPromotionalDishes());
        return "promotions";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/promotions";
    }
}
