/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.sanchez;

/**
 *
 * @author aaron
 */
public class ARRAYS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] array = {{7, 9, 8}, {12, 15, 13}, {7, 5}};
        int sumOdd = 0;
        int sumEven = 0;

        System.out.print("Odd numbers: ");
        for (int[] row : array) {
            for (int num : row) {
                if (num % 2 != 0) {
                    System.out.print(num + " ");
                    sumOdd += num;
                }
            }
        }
        System.out.println("\nSum of odd numbers: " + sumOdd);
        System.out.print("Even numbers: ");
        for (int[] row : array) {
            for (int num : row) {
                if (num % 2 == 0) {
                    System.out.print(num + " ");
                    sumEven += num;
                }
            }
        }
        System.out.println("\nSum of even numbers: " + sumEven);
    }
}
