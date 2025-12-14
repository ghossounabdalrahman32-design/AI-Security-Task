import java.util.Scanner;

public class RC4Cipher {

    // The S array (S-box) of size 256
    public static int[] S = new int[256];
    
    // Key-Scheduling Algorithm (KSA)
    public static void KSA(byte[] key) {
        int keyLength = key.length;

        // 1. Initialize S
        for (int i = 0; i < 256; i++) {
            S[i] = i;
        }

        // 2. Initial permutation of S
        int j = 0;
        for (int i = 0; i < 256; i++) {
            j = (j + S[i] + (key[i % keyLength] & 0xFF)) % 256;
            // Swap S[i] and S[j]
            int temp = S[i];
            S[i] = S[j];
            S[j] = temp;
        }
    }

    // Pseudo-Random Generation Algorithm (PRGA) and XORing (Encryption/Decryption)
    public static byte[] RC4_Process(byte[] input, byte[] key) {
        KSA(key); // Run KSA once for the key

        byte[] output = new byte[input.length];
        int i = 0;
        int j = 0;

        for (int k = 0; k < input.length; k++) {
            // 1. PRGA loop
            i = (i + 1) % 256;
            j = (j + S[i]) % 256;

            // Swap S[i] and S[j]
            int temp = S[i];
            S[i] = S[j];
            S[j] = temp;

            // 2. Generate Keystream Byte (T)
            int t = (S[i] + S[j]) % 256;
            int keystreamByte = S[t];

            // 3. XOR with input
            output[k] = (byte) (input[k] ^ keystreamByte);
        }
        return output;
    }
    
    // Helper to convert byte array to hex string for display
    public static String toHexString(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xFF & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString().toUpperCase();
    }
    
    // Helper to convert hex string to byte array for decryption test
    public static byte[] fromHexString(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                                 + Character.digit(hex.charAt(i+1), 16));
        }
        return data;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the key (string)");
        String keyStr = sc.nextLine();
        byte[] keyBytes = keyStr.getBytes();

        System.out.println("Enter the plain text (string)");
        String pStr = sc.nextLine();
        byte[] pBytes = pStr.getBytes();

        // Encryption
        byte[] encryptedBytes = RC4_Process(pBytes, keyBytes);
        String cipherHex = toHexString(encryptedBytes);
        System.out.println("Cipher text (Hex): " + cipherHex);

        // Decryption
        byte[] cBytes = fromHexString(cipherHex);
        byte[] decryptedBytes = RC4_Process(cBytes, keyBytes);
        String decryptedStr = new String(decryptedBytes);
        System.out.println("Decrypted text: " + decryptedStr);

        sc.close();
    }
}