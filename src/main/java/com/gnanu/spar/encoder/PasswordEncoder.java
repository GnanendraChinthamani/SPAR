package com.gnanu.spar.encoder;

public interface PasswordEncoder {
    String encode(String password);
    boolean verify(String password, String encodedPassword);
}