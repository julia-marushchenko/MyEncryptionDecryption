// Java program to encrypt and decrypt string symmetrically

package com.mains;

import javax.crypto.*;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

// Class Main
public class Main {

    // Main method
    public static void main(String [] str) throws NoSuchAlgorithmException, NoSuchPaddingException,
            IllegalBlockSizeException, BadPaddingException, InvalidKeyException {

        // Text to encrypt
        String str1 = "Hello.";

        SecretKey key = createKey();

        // Printing key to console
        System.out.println("Hashcode of the key " + key.hashCode());

        // Encrypting text
        String encryptedText = toEncrypt("AES", str1, key);

        // Printing to console the encrypted text
        System.out.println("Encrypted text: " + encryptedText);

        // Decrypting text and printing to console
        System.out.println("Original text: " + toDecrypt("AES", encryptedText, key));


    }

    // Creating secret key for encoding
    public static SecretKey createKey () throws NoSuchAlgorithmException {

        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        SecretKey secretKey = keyGenerator.generateKey();
        return secretKey;
    }


    // Method to encode text
    public static String toEncrypt(String algorithm, String input, SecretKey key) throws NoSuchPaddingException,
            NoSuchAlgorithmException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

        Cipher cipher = Cipher.getInstance(algorithm);
        cipher.init(Cipher.ENCRYPT_MODE, key);
        String encryptedText = Base64.getEncoder().encodeToString(cipher.doFinal(input.getBytes()));
        return encryptedText;
    }

    // Method to decrypt
    public static String toDecrypt(String algorithm, String encryptedText, SecretKey key) throws NoSuchPaddingException,
            NoSuchAlgorithmException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

        Cipher cipher = Cipher.getInstance(algorithm);
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte [] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
        String decryptedText = new String(decryptedBytes);
        return decryptedText;
    }

}

