import java.util.Scanner;

public class CaesarCipher {

    public static String encryption(char[] plainText, int k, int n) {
        String cipherText = "";
        for(int i=0; i<plainText.length; i++) {
            int idx=(int) (plainText[i]-'a');
            int cipher=(idx+k)%n;
            char cipherChar=(char) (cipher+'A');
            cipherText+=cipherChar;
        }
        return cipherText;
    }

    public static String decryption(char[] cipherText, int k, int n) {
        String plainText = "";
        for (int i=0; i<cipherText.length; i++) {
            int idx=(int) (cipherText[i]-'A');
            int p;
            
            if (idx<k) {
                p=(n+(idx-k))%n;
            }
            else {
                p=(idx-k)%n;
            }
            char plainChar=(char) (p+'a');
            plainText+=plainChar;
        }
        return plainText;
    }

    public static String[] brutForce(char[] cipherText, int n) {
        String[] ArrayCipher=new String[26];
        for (int k=0; k<26; k++) {
            ArrayCipher[k]=decryption(cipherText, k, n);
        }
        return ArrayCipher;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k, n=26;
        String p, c;
        
        System.out.println("Enter the plain text");
        p=scanner.nextLine();
        
        System.out.println("Enter the Key");
        k=scanner.nextInt();
        scanner.nextLine();
        
        char[] pchar=p.toCharArray();
        System.out.println("Cipher text: "+encryption(pchar, k, 26));
        
        System.out.println("Enter the Cipher text");
        c=scanner.nextLine();
        
        char[] pchar1=c.toCharArray();
        System.out.println("Plain text: "+decryption(pchar1, k, 26));

        String[] ArrayCipher = brutForce(pchar1, 26);
        
        for (int i=0; i<ArrayCipher.length; i++) {
            System.out.println("plain text: " + ArrayCipher[i]);
        }
        
        scanner.close();
    }
}