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
public class seclarge8 {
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
        for (int i=0; i<n; i++){
        for (int j=i+1;j<n;j++){
            if(arr[i]>arr[j]){
              temp= arr[i];
              arr[i]= arr[j];
              arr[j]= temp;
         }
       }
     }
            System.out.println("The second largest number is " + arr[(n-2)]);
   }
}
