package com.example.demo.security;

public class SecurityConstants {
    public static final String SECRET_KEY = "yourSecretKeyForJWTTokenGenerationAndValidation1234567890";
    public static final long EXPIRATION_TIME =600000; //
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}