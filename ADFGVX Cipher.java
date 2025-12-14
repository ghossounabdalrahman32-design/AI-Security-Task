import java.util.Scanner;

public class ADFGVXCipher {

    // Function to remove duplicate characters from the key (adapted for ADFGVX's 36 characters)
    public static String freq(char[] k) {
        int[] fr=new int [36];
        String key="";
        for(int i=0;i<k.length;i++)
        {
            if (k[i]>='a' && k[i]<='z') {
                if (fr[k[i]-'a']==0) {
                    key+=k[i];
                    fr[k[i]-'a']++;
                }
            } else if (k[i]>='0' && k[i]<='9') {
                if (fr[k[i]-'0'+26]==0) {
                    key+=k[i];
                    fr[k[i]-'0'+26]++;
                }
            }
        }
        return key;
    }

    // Function to find the index (i, j) of a character in the 6x6 key matrix
    public static int[] search (char[][] key,char c) {
        int[] index=new int [2];
        for(int i=0;i<6;i++) {
            for(int j=0;j<6;j++) {
                if(key[i][j]==c) { 
                    index [0] =i;
                    index[1] =j;
                    return index;
                }
            }
        }
        return index;
    }

    public static void increption(char[] plainText, char[] k, char[] k2)
    {
        String alphabet="abcdefghijklmnopqrstuvwxyz0123456789";
        char[] alphabetArray=alphabet.toCharArray();
        String s=freq(k);
        k=s.toCharArray();
        
        char[][] key=new char [6] [6];
        int[] fre=new int [36];
        int index=0;
        
        // Key 1 matrix creation
        for(int i=0;i<6;i++) {
            for(int j=0;j<6;j++) {
                if (index<k.length) {
                    key[i][j]=k[index];
                    fre[k[index]-'a']++;
                    index++;
                } else {
                    for(int q=0;q<36;q++) {
                        if (fre[q]==0) {
                            key[i][j]=alphabetArray[q];
                            fre[q]++;
                            break;
                        }
                    }
                }
            }
        }
        
        String adfgvx="ADFGVX";
        char[] adf=adfgvx.toCharArray();
        String cipherText="";
        
        // Substitution (First Stage)
        for(int i=0;i<plainText.length;i++)
        {
            int[] axis=search(key,plainText[i]);
            cipherText+=adf[axis[0]];
            cipherText+=adf[axis[1]];
        }
        
        // Transposition (Second Stage Preparation)
        char[] cipher=cipherText.toCharArray();
        int col=cipherText.length()/k2.length;
        int row=k2.length;
        
        char[][] key2=new char[row][col];
        int index2=0;

        for (int j=0;j<col;j++) {
            for (int i=0;i<row;i++) {
                if (index2<cipher.length) {
                    key2[i][j]=cipher[index2];
                } else {
                    key2[i][j]='A';
                }
                index2++;
            }
        }
        
        // Transposition (Second Stage Execution)
        int[] indexing=new int[26];
        for (int i=0;i<26;i++) {
            indexing[i]=-1;
        }

        for (int i=0;i<k2.length;i++) {
            indexing[k2[i]-'a']=i;
        }

        String cipherTextFinal="";
        
        for(int i=0;i<26;i++) {
            if(indexing[i]!=-1) {
                for (int j=0;j<col;j++) {
                    cipherTextFinal+=key2[indexing[i]][j];
                }
            }
        }
        
        System.out.print("cipher text "+cipherTextFinal);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String p, k, k2;
        
        System.out.println("Enter the plain text");
        p=sc.nextLine();
        
        System.out.println("Enter the Key 1");
        k=sc.nextLine();
        
        System.out.println("Enter the Key 2");
        k2=sc.nextLine();
        
        char[] pchar=p.toCharArray();
        char[] kchar=k.toCharArray();
        char[] k2char=k2.toCharArray();
        
        increption(pchar, kchar, k2char);
        
        sc.close();
    }
}