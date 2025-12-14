import java.util.Scanner;

public class AutoKeyCipher {

    public static String encryptionAutoKey(char[] plainText, char[] key, int n)
    {
        String cipherText="";
        for(int i=0;i<plainText.length;i++)
        {
            int idx=(int) (plainText[i]-'a');
            int idxKey=(int) (key[i]-'a');
            int cipher=(idx+idxKey)%n;
            char cipherChar=(char) (cipher+'A');
            cipherText+=cipherChar;
        }
        return cipherText;
    }

    public static String decryptionAutoKey(char[] cipherText, char[] key, int n)
    {
        String plainText = "";
        for(int i=0;i<cipherText.length;i++)
        {
            int idx=(int) (cipherText[i]-'A');
            int idxKey=(int) (key[i]-'a');
            int p;
            
            if (idx<idxKey)
            {
                p=(n+(idx-idxKey))%n;
            }
            else 
            {
                p=(idx-idxKey)%n;
            }
            char plainChar=(char) (p+'a');
            plainText+=plainChar;
        }
        return plainText;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n=26;
        String p, k, c;

        System.out.println("Enter the plain text (AutoKey)");
        p=scanner.nextLine();

        System.out.println("Enter the Total Key (AutoKey)");
        k=scanner.nextLine();

        char[] pchar=p.toCharArray();
        char[] kchar=k.toCharArray();

        System.out.println("Cipher text: "+encryptionAutoKey(pchar, kchar, n));
        
        System.out.println("Enter the Cipher text (AutoKey)");
        c=scanner.nextLine();
        
        char[] cchar=c.toCharArray();
        System.out.println("Plain text: "+decryptionAutoKey(cchar, kchar, n));
        
        scanner.close();
    }
}