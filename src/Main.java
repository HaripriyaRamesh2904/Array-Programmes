import java.util.Scanner;



public class Main extends BasicIntegerArray01{
    public static void main(String[] args) {

        // Problem 1 : Read and Write integer array with user inputs
//        readWriteArray();

        // Problem 2 : Find duplicate numbers in an array [[ In Progress]]
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements : ");
        int size=sc.nextInt();
        int length=size-1;
        System.out.println("Enter the elements to be occupied: ");
        int[] integerArray=new int[size];
        for(int input=0;input<=length;input++){
            integerArray[input]=sc.nextInt();
        }
        for(int number=0;number<=length;number++) {
            for(int nextNum=number+1;nextNum<=length;nextNum++){
                if(integerArray[number]==integerArray[nextNum]){
                    System.out.println("The duplicate Numbers in an Array are : "+integerArray[number]);
                }
            }

        }






    }
}