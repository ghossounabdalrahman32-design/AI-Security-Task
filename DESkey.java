import java.util.Scanner;

public class DESKeyGeneration {

    public static int[] shiftLift(int[] arr, int round) {
        int shift = 0;
        
        if (round == 1  round == 2  round == 9 || round == 16) {
            shift = 1;
        } else {
            shift = 2;
        }

        for (int s = 0; s < shift; s++) {
            int first = arr[0];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = first;
        }
        return arr;
    }

    static public int[][] sub_key_generation(int[] arr) {
        int n = 56;
        int[][] keyRounds = new int[16][48];
        
        for (int round = 1; round < 17; round++) {
            int[] arrLeft = new int[n / 2];
            int[] arrRight = new int[n / 2];
            
            for (int i = 0; i < n / 2; i++) {
                arrLeft[i] = arr[i];
            }
            
            for (int i = n / 2; i < n; i++) {
                arrRight[i - n / 2] = arr[i];
            }
            
            arrLeft = shiftLift(arrLeft, round);
            arrRight = shiftLift(arrRight, round);

            for (int i = 0; i < n / 2; i++) {
                arr[i] = arrLeft[i];
            }
            
            for (int i = 0; i < n / 2; i++) {
                arr[i + n / 2] = arrRight[i];
            }
            
            int k = 0;
            for(int i = 0; i < 48; i++) { 
                keyRounds[round-1][i] = arr[i]; 
            }
        }
        return keyRounds;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the 56-bit key (56 integers 0 or 1)");
        
        int[] arr = new int[56];
        for(int i = 0; i < 56; i++) {
            arr[i] = sc.nextInt();
        }

        int[][] keyRounds = sub_key_generation(arr);

        System.out.println("Sub-Key Generation Complete.");
        System.out.println("First Sub-Key (Round 1 - 48 bits):");
        for(int i = 0; i < 48; i++) {
            System.out.print(keyRounds[0][i] + " ");
        }
        System.out.println();

        System.out.println("Last Sub-Key (Round 16 - 48 bits):");
        for(int i = 0; i < 48; i++) {
            System.out.print(keyRounds[15][i] + " ");
        }
        System.out.println();
        
        sc.close();
    }
}