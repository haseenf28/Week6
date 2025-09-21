/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week6;

import java.util.*;

/**
 *
 * @author HP
 */
public class primeno5 {
    public static void main (String[] args){
       int c = 0;
        int i,j;
        System.out.println("Prime numbers between 0 and 100 are: ");
        for (i= 1; i<=100; i++){
            c = 0;
        for (j= 2; j<=i/2; j++){
            if (i%j==0){
                c++;
                break;
          }
        }
           if (c==0){
                System.out.print(i + ",");
        }
      }
    }
  }


