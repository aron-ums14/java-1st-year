/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sanchez;
import java.util.*;
/**
 *
 * @author aaron
 */
public class SANCHEZ_Week9 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int lim = Math.min(scan.nextInt(), 50); 
        int[] n = new int[lim], input = new int[1]; 
        int sum = 0, min = 51, max = 0;
        for (int i = 0; i < lim; i++) {
            System.out.println("Enter a numebr " + (i + 1) + ": ");
            input[0] = scan.nextInt(); 
            if (input[0] < 1 || input[0] > 50) { 
                System.out.println("Invalid input, try again: ");
                i = i - 1; 
                continue;
            } else {
                for (int j = 0; j < i; j++) { 
                    if (n[j] == input[0]) {
                        break;
                    }
                }
            }
            n[i] = input[0];
            sum += input[0];
            min = Math.min(min, input[0]);
            max = Math.max(max, input[0]);
        }
        System.out.println("Numbers Entered: ");
        for (int num : n) System.out.print(num + " ");
        System.out.printf("\nSum: %d\nAverage: %.2f\nLowest: %d\nHighest: %d\n", sum, (double) sum / lim, min, max);
    }
}