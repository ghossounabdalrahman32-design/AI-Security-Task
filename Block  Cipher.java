import java.util.Scanner;

public class BlockCipherFunction {

    static public int[] function(int[] x) {
        int[] new_array=new int[12];
        int k=0;
        for (int i=0;i<16;i++)
            if((i+1)%4!=0)
                new_array [k++]=x[i];
        return new_array;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter 16 numbers");
        
        int[] arr = new int[16];
        for(int i=0; i<16; i++) {
            arr[i] = sc.nextInt();
        }

        int[] new_array = new int[12];
        new_array = function(arr);

        System.out.print("output= ");
        for(int i=0;i<12;i++)
            System.out.print(new_array[i]+" ");
        System.out.println();
        
        sc.close();
    }
}