package com.example.prueba9.util;

public class TestHash {
    public static void main(String[] args) {
        String texto = "123";
        String hash = SecurityUtil.sha256(texto);
        System.out.println("Hash de \"" + texto + "\": " + hash);
    }
}