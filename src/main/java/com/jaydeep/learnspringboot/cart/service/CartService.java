package com.jaydeep.learnspringboot.cart.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jaydeep.learnspringboot.cart.dto.CartItemDTO;
import com.jaydeep.learnspringboot.redis.RedisKeys;

@Service
public class CartService {
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    CartService(StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public void addToCart(CartItemDTO cartItem, Long userId) throws Exception {
        String key = RedisKeys.cartKey(userId);

        List<CartItemDTO> cart = getCart(userId);

        Optional<CartItemDTO> existingItem = cart.stream()
                .filter(item -> item.getProductId().toString().equals(cartItem.getProductId().toString())).findFirst();

        if (existingItem.isPresent()) {
            CartItemDTO fetchedItem = existingItem.get();
            fetchedItem.setQuantity(fetchedItem.getQuantity() + 1);
        } else {
            cart.add(cartItem);
        }

        redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(cart));

    }

    public void removeFromCart(CartItemDTO cartItem, Long userId) throws Exception {
        String key = RedisKeys.cartKey(userId);

        List<CartItemDTO> cart = getCart(userId);

        Optional<CartItemDTO> existingItem = cart.stream()
                .filter(item -> item.getProductId().toString().equals(cartItem.getProductId().toString())).findFirst();

        if (!existingItem.isPresent())
            return;
        CartItemDTO fetchedItem = existingItem.get();
        if (fetchedItem.getQuantity() <= 1) {
            cart.remove(fetchedItem);
            return;
        } else {
            fetchedItem.setQuantity(fetchedItem.getQuantity() - 1);
        }

        if (cart.isEmpty()) {
            redisTemplate.delete(key);
        } else {
            redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(cart));
        }

    }

    public List<CartItemDTO> getCart(Long userId) throws Exception {
        String key = RedisKeys.cartKey(userId);

        String value = redisTemplate.opsForValue().get(key);

        if (value == null) {
            return new ArrayList<>();
        }

        return objectMapper.readValue(value,
                objectMapper.getTypeFactory().constructCollectionType(List.class, CartItemDTO.class));

    }

    public void clearCart(Long userId) {
        redisTemplate.delete(RedisKeys.cartKey(userId));
    }

}
