package com.chaya.rbacsystem.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class EncryptionUtil {

    private static final String ALGO = "AES";

    private static final String SECRET = "1234567890123456"; // 16 char key

    public static byte[] encrypt(byte[] data) throws Exception {

        SecretKeySpec key = new SecretKeySpec(SECRET.getBytes(), ALGO);

        Cipher cipher = Cipher.getInstance(ALGO);

        cipher.init(Cipher.ENCRYPT_MODE, key);

        return cipher.doFinal(data);
    }

    public static byte[] decrypt(byte[] encryptedData) throws Exception {

        SecretKeySpec key = new SecretKeySpec(SECRET.getBytes(), ALGO);

        Cipher cipher = Cipher.getInstance(ALGO);

        cipher.init(Cipher.DECRYPT_MODE, key);

        return cipher.doFinal(encryptedData);
    }
}