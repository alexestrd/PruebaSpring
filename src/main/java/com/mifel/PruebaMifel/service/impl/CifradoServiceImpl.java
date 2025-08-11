package com.mifel.PruebaMifel.service.impl;

import com.mifel.PruebaMifel.service.CifradoService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Service
public class CifradoServiceImpl implements CifradoService {

    @Value("${app.security.rsa.public-key}")
    private String rsaPublicKeyBase64;


    @Value("${app.security.rsa.private-key}")
    private String rsaPrivateKeyBase64;

    @Override
    public String cifrar(String datos) throws Exception {

        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        SecretKey llaveSecretaAES = keyGen.generateKey();
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);


        Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        aesCipher.init(Cipher.ENCRYPT_MODE, llaveSecretaAES, new IvParameterSpec(iv));
        byte[] datosCifradosAES = aesCipher.doFinal(datos.getBytes("UTF-8"));


        PublicKey rsaPublicKey = getRsaPublicKey();
        Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        rsaCipher.init(Cipher.ENCRYPT_MODE, rsaPublicKey);
        byte[] llaveCifradaRSA = rsaCipher.doFinal(llaveSecretaAES.getEncoded());


        byte[] resultado = new byte[iv.length + llaveCifradaRSA.length + datosCifradosAES.length];
        System.arraycopy(iv, 0, resultado, 0, iv.length);
        System.arraycopy(llaveCifradaRSA, 0, resultado, iv.length, llaveCifradaRSA.length);
        System.arraycopy(datosCifradosAES, 0, resultado, iv.length + llaveCifradaRSA.length, datosCifradosAES.length);

        return Base64.getEncoder().encodeToString(resultado);
    }

    @Override
    public String descifrar(String datosCifradosBase64) throws Exception {

        byte[] resultadoDecodificado = Base64.getDecoder().decode(datosCifradosBase64);
        int rsaKeySize = 256;


        byte[] iv = new byte[16];
        System.arraycopy(resultadoDecodificado, 0, iv, 0, iv.length);

        byte[] llaveCifradaRSA = new byte[rsaKeySize];
        System.arraycopy(resultadoDecodificado, iv.length, llaveCifradaRSA, 0, llaveCifradaRSA.length);

        byte[] datosCifradosAES = new byte[resultadoDecodificado.length - iv.length - llaveCifradaRSA.length];
        System.arraycopy(resultadoDecodificado, iv.length + llaveCifradaRSA.length, datosCifradosAES, 0, datosCifradosAES.length);


        PrivateKey rsaPrivateKey = getRsaPrivateKey();
        Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        rsaCipher.init(Cipher.DECRYPT_MODE, rsaPrivateKey);
        byte[] llaveSecretaBytes = rsaCipher.doFinal(llaveCifradaRSA);
        SecretKey llaveSecretaAES = new SecretKeySpec(llaveSecretaBytes, "AES");


        Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        aesCipher.init(Cipher.DECRYPT_MODE, llaveSecretaAES, new IvParameterSpec(iv));
        byte[] datosDescifrados = aesCipher.doFinal(datosCifradosAES);

        return new String(datosDescifrados, "UTF-8");
    }


    private PublicKey getRsaPublicKey() throws Exception {
        byte[] publicBytes = Base64.getDecoder().decode(rsaPublicKeyBase64);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(keySpec);
    }


    private PrivateKey getRsaPrivateKey() throws Exception {
        byte[] privateBytes = Base64.getDecoder().decode(rsaPrivateKeyBase64);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePrivate(keySpec);
    }
}
