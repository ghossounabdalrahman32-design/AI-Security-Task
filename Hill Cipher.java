import java.util.Scanner;

public class HillCipher {

    static int find_gcd(int r1, int r2) {
        while (r2 > 0) {
            int q = r1 / r2;
            int r = r1 - (q * r2);
            r1 = r2;
            r2 = r;
        }
        return r1;
    }

    static int inversing(int r1, int r2) {
        int n = r1;
        int t1 = 0, t2 = 1;
        int q, r, t;

        while (r2 > 0) {
            q = r1 / r2;
            r = r1 - q * r2;
            t = t1 - q * t2;

            r1 = r2;
            r2 = r;
            t1 = t2;
            t2 = t;
        }
        
        if (r1 == 1) {
            if (t1 < 0) {
                t1 = n - ((-t1) % n);
            }
            return t1;
        } else {
            return -1;
        }
    }

    public static int[][] inverseKey(int[][] key, int n) {
        // Assume 2x2 matrix for simplicity, as commonly used in lectures
        int det = key[0][0] * key[1][1] - key[0][1] * key[1][0];
        det = det % n;
        if (det < 0) det += n;

        int detInv = inversing(n, det);
        
        if (detInv == -1) return null; // Non-invertible key

        int[][] adj = new int[2][2];
        adj[0][0] = key[1][1];
        adj[1][1] = key[0][0];
        adj[0][1] = -key[0][1];
        adj[1][0] = -key[1][0];

        int[][] keyInv = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                keyInv[i][j] = (adj[i][j] * detInv) % n;
                if (keyInv[i][j] < 0) {
                    keyInv[i][j] += n;
                }
            }
        }
        return keyInv;
    }

    public static String encryption(char[] plainText, int[][] key, int n) {
        String cipherText = "";
        for (int i = 0; i < plainText.length; i += 2) {
            int p1 = plainText[i] - 'a';
            int p2 = plainText[i + 1] - 'a';

            int c1 = (key[0][0] * p1 + key[0][1] * p2) % n;
            int c2 = (key[1][0] * p1 + key[1][1] * p2) % n;

            cipherText += (char) (c1 + 'A');
            cipherText += (char) (c2 + 'A');
        }
        return cipherText;
    }

    public static String decryption(char[] cipherText, int[][] key, int n) {
        String plainText = "";
        int[][] keyInv = inverseKey(key, n);
        
        if (keyInv == null) return "NON_INVERTIBLE_KEY";

        for (int i = 0; i < cipherText.length; i += 2) {
            int c1 = cipherText[i] - 'A';
            int c2 = cipherText[i + 1] - 'A';

            int p1 = (keyInv[0][0] * c1 + keyInv[0][1] * c2) % n;
            int p2 = (keyInv[1][0] * c1 + keyInv[1][1] * c2) % n;

            plainText += (char) (p1 + 'a');
            plainText += (char) (p2 + 'a');
        }
        return plainText;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 26;

        // Example key K = [[9, 4], [5, 7]] -> det=43 mod 26 = 17, detInv=23
        int[][] key = {{9, 4}, {5, 7}};

        System.out.println("Enter the plain text (length must be even)");
        String p = sc.nextLine();
        
        char[] pchar = p.toCharArray();
        
        System.out.println("Cipher text: " + encryption(pchar, key, n));
        
        System.out.println("Enter the Cipher text");
        String c = sc.nextLine();
        
        char[] cchar = c.toCharArray();
        System.out.println("Plain text: " + decryption(cchar, key, n));

        sc.close();
    }
}