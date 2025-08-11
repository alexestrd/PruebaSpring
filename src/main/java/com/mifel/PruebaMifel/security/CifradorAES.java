package com.mifel.PruebaMifel.security;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class CifradorAES {

    private SecretKey llave;
    private byte[] iv;

    public CifradorAES() throws NoSuchAlgorithmException {

        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        this.llave = keyGenerator.generateKey();


        this.iv = new byte[16];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(this.iv);
    }


    public SecretKey getLlave() {
        return llave;
    }

    public byte[] getIv() {
        return iv;
    }
}