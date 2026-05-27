package com.jaydeep.learnspringboot.cart.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CartItemDTO {
    private Long productId;

    private Integer quantity;

}
