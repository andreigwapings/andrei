
/*
Student Name: Minoncia, Julius Andrei M.
Course: BS Information Technology
Activity: Java - 3 DIMENSIONAL
Exercise: Task 2
Description:  Create a 3D array that allows the user to input 8 integer values. 
The program displays the elements by layer and calculates the total sum of all entered values. 
It also allows the user to repeat the process if they choose Y, or end the program if they choose N.

 */

import java.util.Scanner;
public class ThreeDim {
    public static void main(String[] args) {
//         int threeDim[][][] = {{{10,20},{30,40}},{{50,60},{70,80}}};
 
//     for(int l=0;l<threeDim.length;++l)
//     {
//         System.out.println("Layers....." + l);
//          for(int r=0;r<threeDim[l].length; r++)
//     {
//          for(int c=0;c<threeDim[r].length;++c)
//     {
//     System.out.println("threeDim["+l+"]["+r+"]["+c+"]:" + threeDim[l][r][c]);
//     System.out.printf("");
// }
// }
// }
//
 
 
// After Executing the code
        Scanner sc = new Scanner(System.in);
        String choice;
 
        do {
        int[][][] heh = new int[2][2][2];
        int total = 0;
 
        System.out.println("Enter the values of arrays");
 
        for(int l = 0; l < 2; ++l) {
 
        System.out.println("\nLayer[" + l + "]: ");
 
        for(int r = 0; r < 2; ++r) {
 
        for(int c = 0; c < 2; c++) {
 
        System.out.print("Element["+l+"]["+r+"]["+c+"]: ");  
 
        heh [l][r][c] = sc.nextInt();
 
        total += heh [l][r][c];
        }
    }
}
        System.out.println("\nArray has 8 number of elements.");
 
        System.out.println("The total: " + total);
 
        System.out.println("\nDo you want to try again? [Y/N]: ");
 
        choice = sc.next();
       
        } while (choice.equalsIgnoreCase("y") || choice.equals("Y"));

        System.out.println("Ended.");
 
 
    }
}
 