import java.math.BigInteger;
import java.util.Scanner;

public class RSACipher {

    // Extended Euclidean Algorithm to find modular inverse
    public static BigInteger inverse(BigInteger a, BigInteger m) {
        BigInteger m0 = m;
        BigInteger x0 = BigInteger.ZERO;
        BigInteger x1 = BigInteger.ONE;

        if (m.equals(BigInteger.ONE)) return BigInteger.ZERO;

        while (a.compareTo(BigInteger.ONE) > 0) {
            BigInteger q = a.divide(m);
            BigInteger t = m;

            m = a.mod(m);
            a = t;
            t = x0.subtract(q.multiply(x1));
            x0 = x1;
            x1 = t;
        }

        if (x0.compareTo(BigInteger.ZERO) < 0) {
            x0 = x0.add(m0);
        }
        return x0;
    }

    // Function to generate keys (p, q, n, phi, e, d)
    // NOTE: In a real implementation, p and q must be large random primes.
    public static void generateKeys(int pInt, int qInt, int eInt) {
        BigInteger p = BigInteger.valueOf(pInt);
        BigInteger q = BigInteger.valueOf(qInt);
        
        // n = p * q
        BigInteger n = p.multiply(q);
        
        // phi(n) = (p-1) * (q-1)
        BigInteger pMinus1 = p.subtract(BigInteger.ONE);
        BigInteger qMinus1 = q.subtract(BigInteger.ONE);
        BigInteger phiN = pMinus1.multiply(qMinus1);
        
        // Public exponent (e)
        BigInteger e = BigInteger.valueOf(eInt);
        
        // Private exponent (d) = e^-1 mod phi(n)
        BigInteger d = inverse(e, phiN);
        
        System.out.println("Public Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");
    }

    // Encryption: C = P^e mod n
    public static BigInteger encrypt(BigInteger plaintext, BigInteger e, BigInteger n) {
        return plaintext.modPow(e, n);
    }

    // Decryption: P = C^d mod n
    public static BigInteger decrypt(BigInteger ciphertext, BigInteger d, BigInteger n) {
        return ciphertext.modPow(d, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Key Generation (using small primes for test ease)
        System.out.println("Enter prime p (e.g., 61)");
        int p = sc.nextInt();
        System.out.println("Enter prime q (e.g., 53)");
        int q = sc.nextInt();
        System.out.println("Enter public exponent e (e.g., 17)");
        int e = sc.nextInt();
        sc.nextLine(); 

        generateKeys(p, q, e);

        // Calculate n and d for direct use
        BigInteger N = BigInteger.valueOf(p).multiply(BigInteger.valueOf(q));
        BigInteger PHI = BigInteger.valueOf(p - 1).multiply(BigInteger.valueOf(q - 1));
        BigInteger E = BigInteger.valueOf(e);
        BigInteger D = inverse(E, PHI);

        // 2. Encryption and Decryption
        System.out.println("Enter plaintext number P (P < n)");
        BigInteger plaintext = sc.nextBigInteger();

        BigInteger ciphertext = encrypt(plaintext, E, N);
        System.out.println("Cipher text C: " + ciphertext);

        BigInteger decrypted = decrypt(ciphertext, D, N);
        System.out.println("Decrypted text P: " + decrypted);

        sc.close();
    }
}