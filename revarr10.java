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
public class revarr10 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the size of the array");
         int n= sc.nextInt();
         int temp;
        int [] arr= new int[n];
        System.out.println("Enter the array elements.");
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Reversed Array: ");
        for(int j=n-1; j>=0; j--){
        System.out.print(arr[j]+ "  ");
        }
      }
    }
