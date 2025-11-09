import java.util.Scanner;

public class BasicIntegerArray01 {

//     Problem 1 : Read and Write integer array with user inputs
     public static void readWriteArray() {
         Scanner sc = new Scanner(System.in);
         System.out.println("How many numbers in an array : ");
         int size = sc.nextInt();
         int length = size - 1;
         int[] integerArray = new int[size];
         System.out.println("The numbers are  : ");
         for (int input = 0; input <= length; input++) {
             integerArray[input] = sc.nextInt();
         }
         System.out.println("User inputs : ");
         for (int output = 0; output <= length; output++) {
             System.out.println(integerArray[output]);
         }

     }
}
