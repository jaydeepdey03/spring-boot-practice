package com.jaydeep.learnspringboot.redis;

public class RedisKeys {
    public static String cartKey(Long userId) {
        return "cart:" + userId;
    }
}
