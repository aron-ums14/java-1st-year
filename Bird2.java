/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bird2;

/**
 *
 * @author aaron
 */
public class Bird2 {

        String color;
        boolean canFly;
        String WingSize;
        double NeckSize;
         public void setCanFly(boolean x){
             canFly = x;
        }
          public void setColor(String color){
             this.color = color;
         }
      public void setWingSize(String size){
          WingSize = size;
      }
       public void setNeckSize(double size){
            NeckSize = size;
       }
       public boolean getsetCanFly() {return canFly;}
       public String getColor() {return color;}
       public String getWingsize() {return WingSize;}
       public double getNeckSize() {return NeckSize;}
       public void getSound(){ 
           System.out.println("chirp chirp");
    }
}
