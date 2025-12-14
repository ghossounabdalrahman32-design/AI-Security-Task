import java.util.Scanner;

public class MultiplicativeCipher {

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

    public static String encryption(char[] plainText, int k, int n) {
        if (find_gcd(n, k) != 1) return "invalid key";
        
        String cipherText = "";
        for (int i = 0; i < plainText.length; i++) {
            int idx = (int) (plainText[i] - 'a');
            int cipher = (idx * k) % n;
            char cipherChar = (char) (cipher + 'A');
            cipherText += cipherChar;
        }
        return cipherText;
    }

    public static String decryption(char[] cipherText, int k, int n) {
        int kk = inversing(n, k);
        if (kk == -1) return "not decryption (invalid key)";
        
        String plainText = "";
        for (int i = 0; i < cipherText.length; i++) {
            int idx = (int) (cipherText[i] - 'A');
            int p;
            
            p = (idx * kk) % n;
            
            char plainChar = (char) (p + 'a');
            plainText += plainChar;
        }
        return plainText;
    }
    
    public static String[] brutForce(char[] cipherText, int n) {
        int[] validKeys = {1, 3, 5, 7, 9, 11, 15, 17, 19, 21, 23, 25};
        String[] ArrayCipher = new String[validKeys.length]; 
        
        for (int i = 0; i < validKeys.length; i++) {
            int k = validKeys[i];
            ArrayCipher[i] = "k=" + k + ": " + decryption(cipherText, k, n); 
        }
        return ArrayCipher;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k, n = 26;
        String p, c;

        System.out.println("Enter the plain text");
        p = sc.nextLine();
        
        System.out.println("Enter the key (must be coprime with 26)");
        k = sc.nextInt();
        sc.nextLine(); 
        
        char[] pchar = p.toCharArray();
        String cipherText = encryption(pchar, k, 26);
        System.out.println("Ciphertext: " + cipherText);
        
        System.out.println("---");

        System.out.println("Enter the Cipher text");
        c = sc.nextLine();
        
        System.out.println("Enter the key (same as encryption key)");
        k = sc.nextInt();
        sc.nextLine();
        
        char[] cchar = c.toCharArray();
        System.out.println("Plain text: " + decryption(cchar, k, 26));

        System.out.println("---");

        System.out.println("Enter the Cipher text for Brute Force");
        String c_brute = sc.nextLine();
        char[] cchar_brute = c_brute.toCharArray();
        
        System.out.println("\nApplying Brute Force Attack:");
        String[] ArrayCipher = brutForce(cchar_brute, n);
        
        for (int i = 0; i < ArrayCipher.length; i++) {
            System.out.println(ArrayCipher[i]);
        }
        
        sc.close();
    }
}