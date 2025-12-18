import java.util.Scanner;

public class DESCipher {

    private static final int[][] SBOX1 = {
        {14, 4, 13, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7},
        {0, 15, 7, 4, 14, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8},
        {4, 1, 14, 8, 13, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0},
        {15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, 13}
    };

    public static int F(int rightBlock, int subKey) {
        int result = rightBlock ^ subKey;
        int output = 0;
        for (int i = 0; i < 4; i++) {
            int input4Bits = (result >> (i * 4)) & 0xF;
            int sBoxValue = SBOX1[i % 4][input4Bits]; 
            output |= (sBoxValue << (i * 4));
        }
        return output;
    }

    public static int encryptRound(int left, int right, int subKey) {
        int newLeft = right;
        int newRight = left ^ F(right, subKey);
        return (newLeft << 16) | (newRight & 0xFFFF); 
    }

    public static String processDES(String input, int key, int numRounds) {
        int block = (int) Long.parseLong(input, 16); 
        int left = block >>> 16;
        int right = block & 0xFFFF;
        int subKey = key & 0xFFFF;

        for (int round = 0; round < numRounds; round++) {
            int resultBlock = encryptRound(left, right, subKey);
            left = resultBlock >>> 16;
            right = resultBlock & 0xFFFF;
        }

        int finalBlock = (right << 16) | (left & 0xFFFF);
        return String.format("%08X", finalBlock);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the key (max 4 hex digits for simplified key)");
        String keyStr = sc.nextLine();
        int key = Integer.parseInt(keyStr, 16);

        System.out.println("Enter the data block (max 8 hex digits)");
        String pStr = sc.nextLine();

        String cipherHex = processDES(pStr, key, 16);
        System.out.println("Cipher text (Hex): " + cipherHex);
        
        sc.close();
    }
}
