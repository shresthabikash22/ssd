package com.example.als;


import java.util.Random;

public class OneTimePad {

    // Convert string to bytes
    public static byte[] stringToBytes(String message) {
        return message.getBytes();
    }

    // Convert bytes to string
    public static String bytesToString(byte[] bytes) {
        return new String(bytes);
    }

    // Generate a random key (same length as message)
    public static byte[] generateKey(int length) {
        byte[] key = new byte[length];
        Random random = new Random();
        random.nextBytes(key);
        return key;
    }

    // Encrypt or Decrypt using XOR
    public static byte[] otp(byte[] message, byte[] key) {
        byte[] result = new byte[message.length];
        for (int i = 0; i < message.length; i++) {
            result[i] = (byte) (message[i] ^ key[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        String message = "MY NAME IS UNKNOWN";

        // Convert message to bytes
        byte[] messageBytes = stringToBytes(message);

        // Generate OTP key
        byte[] key = generateKey(messageBytes.length);

        // Encrypt
        byte[] cipherBytes = otp(messageBytes, key);

        // Decrypt
        byte[] decryptedBytes = otp(cipherBytes, key);

        // Display results
        System.out.println("Original Message: " + message);
        System.out.print("Key (bytes): ");
        for (byte b : key) System.out.print(b + " ");
        System.out.println();

        System.out.print("Cipher (bytes): ");
        for (byte b : cipherBytes) System.out.print(b + " ");
        System.out.println();

        System.out.println("Decrypted Message: " + bytesToString(decryptedBytes));
    }
}