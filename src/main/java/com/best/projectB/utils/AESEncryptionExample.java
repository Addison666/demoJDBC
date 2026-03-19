package com.best.projectB.utils;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESEncryptionExample {

    public static void main(String[] args) throws Exception {
        try {
            // 生成密钥
            SecretKey key = generateKey();
            String originalData = "admin";
            System.out.println("Original: " + originalData);

            // 加密数据
            String encryptedData = encrypt(originalData, key);
            System.out.println("Encrypted: " + encryptedData);

            // 解密数据
            String decryptedData = decrypt(encryptedData, key);
            System.out.println("Decrypted: " + decryptedData);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //qvtRCjAVaP5ZF31erL5abQ==

    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256); // 可以选择128, 192或256位密钥长度
        return keyGenerator.generateKey();
    }

    public static String encrypt(String data, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes); // 将加密后的字节转换为Base64编码的字符串
    }

    public static String decrypt(String encryptedData, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedData)); // 将Base64编码的字符串解码为字节数组
        return new String(decryptedBytes);
    }
    }
