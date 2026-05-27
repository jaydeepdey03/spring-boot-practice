package com.jaydeep.learnspringboot.cart.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jaydeep.learnspringboot.cart.dto.AddToCartRequest;
import com.jaydeep.learnspringboot.cart.dto.CartItemDTO;
import com.jaydeep.learnspringboot.cart.service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public String addToCart(
            @RequestBody AddToCartRequest request) throws Exception {

        Long userId = 1L;

        cartService.addToCart(

                new CartItemDTO(
                        request.getProductId(),
                        request.getQuantity()),
                userId);

        return "Added to cart";
    }

    @GetMapping
    public Object getCart() throws Exception {
        return cartService.getCart(1L);
    }
}