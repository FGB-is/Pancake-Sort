import java.util.Scanner;

public class Main {
    //#region printPancakes
    public static void Flip(int[] pancakes, int k, int IndexOfBiggestPancake) {                                                // Flip the pancakes
        int temp;
        for (int i = 0; i < k / 2; i++) {
            temp = pancakes[i];
            pancakes[i] = pancakes[k - i - 1];
            pancakes[k - i - 1] = temp;
        }

    }

    public static void PancakeSortAlgorithm(int[] pancakes) {
       int  IndexOfBiggestPancake=0;  
       for (int i=IndexOfBiggestPancake;i<pancakes.length;i++){                       // Find the index of the biggest pancake
         if (pancakes[i] > pancakes[IndexOfBiggestPancake]) {                        
             IndexOfBiggestPancake = i;
         }
       }

    }
    public static void printPancakes(int[] pancakes) {                               // Print the sorted pancakes
        System.out.println("The sorted pancake are:");
        for (int i = 0; i < pancakes.length; i++) {
            System.out.println("Pancake " + (i + 1) + ": " + pancakes[i]);
        }
    }
    //#endregion
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of Pancake you need: ");                     // Number of pancakes
        int NumberOfPancake=input.nextInt();
            if (NumberOfPancake<=0){                                                // Check if the number of pancakes is valid
                System.out.println("Please enter a valid number of pancake");
                System.exit(0);
            }
            else
            {                                                                       // Create an array to store the sizes of the pancakes
                int[] pancakes = new int[NumberOfPancake];
                    for (int i = 0; i < NumberOfPancake; i++) {
                    System.out.print("Enter the size of pancake " + (i + 1) + ": ");
                    pancakes[i] = input.nextInt();
                    }
                
                

            }

    }
}