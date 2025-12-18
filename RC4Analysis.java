import java.util.Scanner;

public class RC4Analysis {
    
    public static int[] get_Binary_Derivative(int[] arr) {
        int[] d = new int[arr.length - 1];
        for (int i = 0; i < arr.length - 1; i++) {
            d[i] = arr[i] ^ arr[i + 1];
        }
        return d;
    }

    public static void change_Point_Test(int[] d) {
        int nonZero = 0;
        
        for (int i = 0; i < d.length; i++) {
            if (d[i] != 0) {
                nonZero++;
            }
        }
        
        System.out.println("Non Zero Derivatives: " + nonZero);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter stream length (N)");
        int n = sc.nextInt();
        
        int[] stream = new int[n];
        System.out.println("Enter " + n + " stream values (0-255)");
        for (int i = 0; i < n; i++) {
            stream[i] = sc.nextInt();
        }
        
        int[] derivative = get_Binary_Derivative(stream);
        
        System.out.println("Binary Derivative:");
        for (int val : derivative) {
            System.out.print(val + " ");
        }
        System.out.println();
        
        change_Point_Test(derivative);
        
        sc.close();
    }
}