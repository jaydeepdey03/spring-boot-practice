package com.jaydeep.learnspringboot.security;

public class SecurityConstants {
        public static final String SECRET_KEY = "mysecretkeymysecretkeymysecretkey";

        public static final long JWT_EXPIRATION = 1000 * 60 * 60;

        public static final String JWT_HEADER = "Authorization";

        public static final String JWT_PREFIX = "Bearer ";
}