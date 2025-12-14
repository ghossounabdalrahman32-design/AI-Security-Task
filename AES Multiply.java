import java.util.Scanner;

public class AESMultiply {

    // Function to perform multiplication in GF(2^8)
    // This is the implementation of the three cases for multiplication by 0x02 and 0x03
    public static int MultiplyByte(int Byte, int Value) {
        
        if (Value == 1) return Byte; // Case 1: Multiply by 0x01 (Value itself)
        
        // Handling for 0x02 and 0x03
        if (Value == 2 || Value == 3) {
            
            // Perform non-cyclical left shift (equivalent to multiplication by x)
            int result = Byte << 1; 
            
            // Check the 8th bit (Most Significant Bit - MSB) before the shift
            int msb = (Byte >> 7) & 1; 

            // If MSB was 1, XOR with the irreducible polynomial (0x1B)
            if (msb == 1) {
                result = result ^ 0x1B;
            }

            // Masking to ensure the result is only 8 bits (Byte)
            result = result & 0xFF;

            // If Value is 0x03, then it is (0x02 * Byte) XOR (0x01 * Byte)
            if (Value == 3) {
                result = result ^ Byte;
            }
            
            return result;
        } 
        
        // If Value is 0 (or any other value not specified in the snippet, we return 0)
        return 0; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the byte to multiply (decimal 0-255 or hex)");
        // We will accept decimal input for simplicity as in the lecture snippets
        int byteToMultiply = sc.nextInt(); 

        System.out.println("Enter the multiplying value (1, 2, or 3)");
        int value = sc.nextInt();
        
        int result = MultiplyByte(byteToMultiply, value);
        
        // Output result in both decimal and hexadecimal formats
        System.out.println("Result (Decimal): " + result);
        System.out.println("Result (Hex): " + String.format("0x%02X", result));

        sc.close();
    }
}