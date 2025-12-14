import java.util.Scanner;

public class PlayfairCipher {

    public static String divPlainText(char[] plainText) {
        String pt="";
        for (int i=0;i<plainText.length;i++) {
            pt+=plainText[i];
            if(i!=plainText.length-1 && plainText[i]==plainText[i+1])
                pt+='x';
        }
        if (pt.length%2!=0)
            pt+='x';
        return pt;
    }

    public static String freq(char[] k) {
        int[] fr=new int [26];
        String key="";
        for(int i=0;i<k.length;i++)
        {
            if (fr[k[i]-'a']==0)
            {
                key+=k[i];
                fr[k[i]-'a']++;
            }
        }
        return key;
    }

    public static int[] search (char[][] key,char c) {
        int[] index=new int [2];
        for(int i=0;i<5;i++) {
            for(int j=0;j<5;j++) {
                if(key[i][j]==c  (key[i][j]=='i' && c=='j')  (key[i][j]=='j' && c=='i')) {
                    index [0] =i;
                    index[1] =j;
                    return index;
                }
            }
        }
        return index;
    }

    public static void increption(char[] plainText, char[] k)
    {
        String p=divPlainText(plainText);
        plainText = p.toCharArray();
        String Key=freq(k);
        k=Key.toCharArray();
        
        char[][] key=new char [5] [5];
        int[] fre=new int [26];
        fre['j'-'a']=1;
        int index=0;
        
        for(int i=0;i<5;i++) {
            for(int j=0;j<5;j++) {
                if (index < k.length) {
                    key[i][j]=k[index];
                    fre[k[index]-'a']++;
                    index++;
                } else {
                    for(int q=0;q<26;q++) {
                        if (fre[q]==0 && q!='j'-'a') {
                            key[i][j]=(char) (q+(int)('a'));
                            fre[q]++;
                            break;
                        }
                    }
                }
            }
        }
        
        char[] cipherText=new char[plainText.length];
        for (int i=0;i<plainText.length;i+=2) {
            int[] axis1=search(key,plainText[i]);
            int[] axis2=search(key,plainText[i+1]);

            if(axis1[0]==axis2[0]) {
                cipherText[i]=Character.toUpperCase(key[axis1[0]][(axis1[1]+1)%5]);
                cipherText[i+1]=Character.toUpperCase(key[axis2[0]][(axis2[1]+1)%5]);
            } else if (axis1[1]==axis2[1]) {
                cipherText[i]=Character.toUpperCase(key[(axis1[0]+1)%5][axis1[1]]);
                cipherText[i+1]=Character.toUpperCase(key[(axis2[0]+1)%5][axis2[1]]);
            } else {
                cipherText[i]=Character.toUpperCase(key[axis1[0]][axis2[1]]);
                cipherText[i+1]=Character.toUpperCase(key[axis2[0]][axis1[1]]);
            }
        }

        for (int i=0;i<cipherText.length;i++) {
            System.out.print(cipherText[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String p, k;
        
        System.out.println("Enter the plain text");
        p=sc.nextLine();
        
        System.out.println("Enter the Key");
        k=sc.nextLine();
        
        char[] pchar=p.toCharArray();
        char[] kchar=k.toCharArray();
        
        increption(pchar, kchar);
        
        sc.close();
    }
}