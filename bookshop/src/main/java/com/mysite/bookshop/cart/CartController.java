package com.mysite.bookshop.cart;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@RequestMapping("/cart")
@RequiredArgsConstructor
@Controller
public class CartController {
    private final CartService cartService;

    @GetMapping("/create/{id}")
	public String cartCreate() {

		return "cart/cart_form";
	}
}
