/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quizarrs;

/**
 *
 * @author aaron
 */
import java.util.*;

/* 
Create 2 arrays of the same length 

1st array - Generate or input (Scanner) numbers bet (1 - 15)

2nd array - Re arrange the values of the 1st array 
even@ the top 
odd the bottom

*/


public class Q1 {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    
    int[] arr1 = new int[5];
    System.out.println("Input 5 numbers only reach (1 - 15): ");
    for (int i = 0; i < arr1.length; i++) {
      int number;
      while (true) {
        number = in.nextInt();
        if (number >= 1 && number <= 15) {
          arr1[i] = number;
          break; 
        } else {
          System.out.println("Invalid input. Please enter a number between 1 and 15:");
        }
      }
    }
   
    int odd = 0;
    int even = 0;
    int[] evens = new int[5]; 
    int[] odds = new int[5]; 
    for (int i = 0; i < arr1.length; i++) {
      if (arr1[i] % 2 == 0) {
        evens[even] = arr1[i];
        even++;
      } else {
        odds[odd] = arr1[i];
        odd++;
      }
    }

 
    System.out.print("Even numbers: ");
    for (int i = 0; i < even; i++) {
      System.out.print(evens[i] + " ");
    }
    System.out.println(); 

    
    System.out.print("Odd numbers: ");
    for (int i = 0; i < odd; i++) {
      System.out.print(odds[i] + " ");
    }
    System.out.println(); 
    
    in.close();
  }
}