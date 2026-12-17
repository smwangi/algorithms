package arrays;

import java.util.stream.IntStream;
import java.util.Scanner;
/**
 * ArrayLeftShift
 * 
    Firstly we declare the size of the array and create an array ” arr ” and store the elements of the array in it.
    
    Next scan the shift variable which denotes the number of times the array is supposed to be rotated.
    
    Create another array called ” temp ” and discard full rotations using modulo.
    
    Then store the elements of the initial array ” arr ” in the ” temp ” array by using the logic below.
    
    In the end, print the elements in the ” temp ” array which contains the shifted elements of the initial array.

 */
public class ArrayLeftShift {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter size of the array.. ");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        
        System.out.println("Enter array elements..");
        for(int i = 0; i< size;i++){
            arr[i] = scanner.nextInt();
        }

        int[] temp = new int[size];
        System.out.println("Enter number of times to shift: ");
        int shift = scanner.nextInt();

        scanner.close();

        // There is nothing to move in an empty array, and modulo zero is undefined.
        if (size == 0) {
            return;
        }
        shift = Math.floorMod(shift, size);

        int j = 0;

        for(int i = 0;i < size;i++){

            if (i >= size - shift) {
                temp[i] = arr[j];
                j= j+1;
            }else{
                temp[i] = arr[shift+i];
            }
        }
        IntStream str = IntStream.of(temp);
        str.forEach(x -> System.out.print(x+" "));
    }
}